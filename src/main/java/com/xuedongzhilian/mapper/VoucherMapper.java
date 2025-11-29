package com.xuedongzhilian.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xuedongzhilian.entity.Voucher;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author 范晴晴
 * @since 2025-11-29
 */
public interface VoucherMapper extends BaseMapper<Voucher> {

    List<Voucher> queryVoucherOfShop(@Param("shopId") Long shopId);
}
