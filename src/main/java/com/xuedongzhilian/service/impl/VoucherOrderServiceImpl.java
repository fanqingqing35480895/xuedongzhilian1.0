package com.xuedongzhilian.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.xuedongzhilian.config.RedissonConfig;
import com.xuedongzhilian.dto.Result;
import com.xuedongzhilian.entity.VoucherOrder;
import com.xuedongzhilian.mapper.VoucherOrderMapper;
import com.xuedongzhilian.service.ISeckillVoucherService;
import com.xuedongzhilian.service.IVoucherOrderService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xuedongzhilian.utils.RedisIdWorker;
import com.xuedongzhilian.utils.UserHolder;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.redis.connection.stream.*;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 范晴晴
 * @since 2025-11-29
 */

@Slf4j
@Service
public class VoucherOrderServiceImpl extends ServiceImpl<VoucherOrderMapper, VoucherOrder> implements IVoucherOrderService {

    @Resource
    private ISeckillVoucherService seckillVoucherService;

    @Resource
    private StringRedisTemplate stringRedisTemplate;
    @Resource
    private RedisIdWorker redisIdWorker;
    @Resource
    private RedissonConfig redissonConfig;
    @Autowired
    private RedissonClient redissonClient;

    //导入lua脚本
    private static final DefaultRedisScript<Long> SECKILL_SCRIPT;
    static {
        SECKILL_SCRIPT = new DefaultRedisScript<>();
        SECKILL_SCRIPT.setLocation(new ClassPathResource("seckill.lua"));
        SECKILL_SCRIPT.setResultType(Long.class);
    }

    //创建单线程的线程池（异步处理线程池）
    private static final ExecutorService SECKILL_ORDER_EXECUTOR= Executors.newSingleThreadExecutor();

    private IVoucherOrderService proxy;

    //在类初始化完毕后，会执行这个方法，随时都是有可能执行的
    //@PostConstruct
    private void init(){
        //SECKILL_ORDER_EXECUTOR.submit(new VoucherOrderHandler());
    }

    private class VoucherOrderHandler implements Runnable{

        String queueName="stream.orders";
        //这个任务要取出订单
        @Override
        public void run() {
            while (true){
                //1.获取队列中的订单信息(take():是阻塞方法，会一直阻塞，知道队列中有数据，或者线程被中断）
                try {
                    // 1.获取消息队列中的订单信息 XREADGROUP GROUP g1 c1 COUNT 1 BLOCK 2000 STREAMS streams.order  >
                    List<MapRecord<String, Object, Object>> list = stringRedisTemplate.opsForStream().read(
                            Consumer.from("g1", "c1"),
                            StreamReadOptions.empty().count(1).block(Duration.ofSeconds(2)),
                            StreamOffset.create(queueName, ReadOffset.lastConsumed())
                    );
                    // 2.判断订单信息是否为空
                    if (list == null || list.isEmpty()) {
                        // 如果为null，说明没有消息，继续下一次循环
                        continue;
                    }
                    // 解析数据(解析消息中的订单）
                    MapRecord<String, Object, Object> record = list.get(0);
                    Map<Object, Object> values = record.getValue();
                    VoucherOrder voucherOrder = BeanUtil.fillBeanWithMap(values, new VoucherOrder(), true);
                    // 3.创建订单(如果获取成功，可以下单）
                    createVoucherOrder(voucherOrder);
                    // 4.确认消息 XACK（ACK确认SACK stream.orders g1 id)
                    stringRedisTemplate.opsForStream().acknowledge("s1", "g1", record.getId());
                }  catch (Exception e) {
                    log.error("处理订单异常", e);
                    //处理异常消息
                    handlePendingList();
                }
            }
        }
        private void handlePendingList(){
            //死循环
            while (true) {
                try {
                    // 1.获取pending-list中的订单信息 XREADGROUP GROUP g1 c1 COUNT 1 BLOCK 2000 STREAMS s1 0
                    List<MapRecord<String, Object, Object>> list = stringRedisTemplate.opsForStream().read(
                            Consumer.from("g1", "c1"),
                            StreamReadOptions.empty().count(1),
                            StreamOffset.create("stream.orders", ReadOffset.from("0"))
                    );
                    // 2.判断订单信息是否为空
                    if (list == null || list.isEmpty()) {
                        // 如果为null，说明pending-list没有异常消息，结束循环
                        break;
                    }
                    // 解析数据(解析消息中的订单）
                    MapRecord<String, Object, Object> record = list.get(0);
                    Map<Object, Object> values = record.getValue();
                    VoucherOrder voucherOrder = BeanUtil.fillBeanWithMap(values, new VoucherOrder(), true);
                    // 3.创建订单(如果获取成功，可以下单）
                    createVoucherOrder(voucherOrder);
                    // 4.确认消息 XACK（ACK确认SACK stream.orders g1 id)
                    stringRedisTemplate.opsForStream().acknowledge("s1", "g1", record.getId());
                } catch (Exception e) {
                    log.error("处理pendding-list订单异常", e);
                    try{
                        //休眠20毫秒
                        Thread.sleep(20);
                    }catch(InterruptedException interruptedException){
                        interruptedException.printStackTrace();
                    }
                }
            }
        }
    }
//    // 用于线程池处理的任务
//// 当初始化完毕后，就会去从对列中去拿信息
//    private BlockingQueue<VoucherOrder>orderTasks=new ArrayBlockingQueue<>(1024*1024);
//    private class VoucherOrderHandler implements Runnable{
//
//        //这个任务要取出订单
//        @Override
//        public void run() {
//            while (true){
//                //1.获取队列中的订单信息(take():是阻塞方法，会一直阻塞，知道队列中有数据，或者线程被中断）
//                try {
//                    //1.获取阻塞队列中的订单信息
//                    VoucherOrder voucherOrder = orderTasks.take();
//                    //2.创建订单
//                    handleVoucherOrder(voucherOrder);
//                } catch (InterruptedException e) {
//                    log.error("处理订单异常",e);
//                }
//            }
//        }
//    }
    private void handleVoucherOrder(VoucherOrder voucherOrder){

        //1.获取用户
        Long userId = voucherOrder.getUserId();
        //2.创建锁对象
        RLock lock = redissonClient.getLock("lock:order:" + userId);
      //3.获取锁
        boolean isLock = lock.tryLock();
        //4.判断是否获取锁成功
        if(!isLock){
            //获取锁失败，返回错误或者重试
            log.error("不允许重复下单！");
            return;
        }
        try {
            //注意：由于是spring的事务是放在threadLocal中，此时的是多线程，事务会失效
            // 需要通过代理对象调用，确保事务生效
            proxy.createVoucherOrder(voucherOrder);
        } finally {
            // 释放锁 (修复变量名)
            lock.unlock();
        }

    }
    @Override
    public Result seckillVoucher(Long voucherId) {
        //获取用户
        Long userId = UserHolder.getUser().getId();
        //获取订单id
        long orderId=redisIdWorker.nextId("order");
        // 1.执行lua脚本
        Long result = stringRedisTemplate.execute(
                SECKILL_SCRIPT,
                Collections.emptyList(),
                voucherId.toString(), userId.toString(),String.valueOf(orderId)
        );
        int r = result.intValue();
        // 2.判断结果是否为0
        if (r != 0) {
            // 2.1.不为0 ，代表没有购买资格
            return Result.fail(r == 1 ? "库存不足" : "不能重复下单");
        }
        //3.获取代理对象
        proxy=(IVoucherOrderService)AopContext.currentProxy();
        // 3.返回订单id
        return Result.ok(orderId);
    }

    //没有使用消息队列的代码
//    @Override
//    public Result seckillVoucher(Long voucherId) {
//        //获取用户
//        Long userId = UserHolder.getUser().getId();
//        // 1.执行lua脚本
//        Long result = stringRedisTemplate.execute(
//                SECKILL_SCRIPT,
//                Collections.emptyList(),
//                voucherId.toString(), userId.toString()
//        );
//        int r = result.intValue();
//        // 2.判断结果是否为0
//        if (r != 0) {
//            // 2.1.不为0 ，代表没有购买资格
//            return Result.fail(r == 1 ? "库存不足" : "不能重复下单");
//        }
//        //2.2为0，代表有购买资格，把下单信息保存到阻塞队列
//        VoucherOrder voucherOrder=new VoucherOrder();
//        //2,3订单id
//        long orderId=redisIdWorker.nextId("order");
//        voucherOrder.setId(orderId);
//
//        //2.4用户id
//        voucherOrder.setUserId(userId);
//        //2.5代金卷id
//        voucherOrder.setVoucherId(voucherId);
//        //2.6放入阻塞队列//TODO 保存阻塞队列
//        orderTasks.add(voucherOrder);
//
//        //3.获取代理对象
//        proxy=(IVoucherOrderService)AopContext.currentProxy();
//        // 3.返回订单id
//        return Result.ok(orderId);
//    }


 /*

    @Override
    //@Transactional  //@Transactional：在一个方法中对两张表进行操作(如以下：扣减库存创建订单）
    public Result seckillVoucher(Long voucherId) {
        //1.查询优惠券
        SeckillVoucher voucher = seckillVoucherService.getById(voucherId);

        //2.判断秒杀是否开始
        if (voucher.getBeginTime().isAfter(LocalDateTime.now())) {
            //尚未开始
            return Result.fail("秒杀尚未开始");
        }
        //3.判断渺少是否结束
        if (voucher.getEndTime().isBefore(LocalDateTime.now())) {
            //尚未开始
            return Result.fail("秒杀尚未开始");
        }
        //4.判断库存是否充足
        if (voucher.getStock() < 1) {
            //库存不足
            return Result.fail("库存不足");
        }

        //加锁
        Long userId = UserHolder.getUser().getId();
        /**
         * 方法一：线程并发问题（单体架构）
         */
//        //先获取锁在释放锁
//        synchronized(userId.toString().intern()) {
//
//            //获取代理对象（事务）
//            IVoucherOrderService proxy=(IVoucherOrderService) AopContext.currentProxy();
//            return proxy.createVoucherOrder(voucherId);
//        }

        /**
         * 方法二：线程并发问题（分布式架构）线程并发
         */




/*
        //获取锁对象
//        SimpleRedisLock lock = new SimpleRedisLock("order:" + userId, stringRedisTemplate);
        RLock lock = redissonClient.getLock("order:" + userId);
        //获取锁
        boolean isLock = lock.tryLock();
        //判断是否获取锁成功
        if(!isLock){
            //获取锁失败
            return Result.fail("不允许重复下单");
        }
        try{
            //获取代理对象（事务）
            IVoucherOrderService proxy=(IVoucherOrderService) AopContext.currentProxy();
            return proxy.createVoucherOrder(voucherId);
        }finally {
            //释放锁
            lock.unlock();
        }
    }
*/

    @Transactional
    public void createVoucherOrder(VoucherOrder voucherOrder) {
        Long userId = voucherOrder.getUserId();

            // 5.1.查询订单
            int count = query().eq("user_id", userId).eq("voucher_id", voucherOrder.getVoucherId()).count();
            // 5.2.判断是否存在
            if (count > 0) {
                // 用户已经购买过了
                log.error("用户已经购买过一次！");
                return;
            }

            // 6.扣减库存
            boolean success = seckillVoucherService.update()
                    .setSql("stock = stock - 1") // set stock = stock - 1
                    .eq("voucher_id", voucherOrder.getVoucherId()).gt("stock", 0) // where id = ? and stock > 0
                    .update();
            if (!success) {
                // 扣减失败
                log.error("库存不足！");
                return;
            }

//            // 7.创建订单
//            VoucherOrder voucherOrder = new VoucherOrder();
//            // 7.1.订单id
//            long orderId = redisIdWorker.nextId("order");
//            voucherOrder.setId(orderId);
//            // 7.2.用户id
//            voucherOrder.setUserId(userId);
//            // 7.3.代金券id
//            voucherOrder.setVoucherId(voucherOrder);
           //7.创建订单
            save(voucherOrder);

//            // 7.返回订单id
//            return Result.ok(voucherOrder);

    }
}
