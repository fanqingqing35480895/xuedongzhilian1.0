package com.xuedongzhilian.service.impl;

import com.xuedongzhilian.entity.SeckillVoucher;
import com.xuedongzhilian.mapper.SeckillVoucherMapper;
import com.xuedongzhilian.service.ISeckillVoucherService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 秒杀优惠券表，与优惠券是一对一关系 服务实现类
 * </p>
 *
 * @author 范晴晴
 * @since 2025-11-29
 */
@Service
public class SeckillVoucherServiceImpl extends ServiceImpl<SeckillVoucherMapper, SeckillVoucher> implements ISeckillVoucherService {

}
