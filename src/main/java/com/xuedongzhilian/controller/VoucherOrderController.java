package com.xuedongzhilian.controller;


import com.xuedongzhilian.dto.Result;
import com.xuedongzhilian.service.IVoucherOrderService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 范晴晴
 * @since 2025-11-29
 */

/**
 * 秒杀卷抢购
 * 秒杀优惠券订单
 * 秒杀优惠券订单表，保存用户购买的秒杀优惠券信息
 * 订单id、用户id、优惠券id、支付方式、订单状态、下单时间、支付时间、退款时间、订单金额、优惠券金额、实付金额、订单备注、用户名、手机号、地址、收货人、订单号、支付流水号、创建时间、更新时间、删除时间、是否删除
 */
@RestController
@RequestMapping("/voucher-order")
public class VoucherOrderController {


    @Resource
    private IVoucherOrderService iVoucherOrderService;

    @PostMapping("seckill/{id}")
    public Result seckillVoucher(@PathVariable("id") Long voucherId) {
        return iVoucherOrderService.seckillVoucher(voucherId);
    }
}
