package com.xuedongzhilian.service;

import com.xuedongzhilian.dto.Result;
import com.xuedongzhilian.entity.Shop;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 范晴晴
 * @since 2025-11-29
 */
public interface IShopService extends IService<Shop> {

    /**
     * 利用redis缓存进行查询功能
     *
     * 根据id查询商铺信息
     * @param id 商铺id
     * @return 商铺详情数据
     */
    Result queryById(Long id);

    /**
     * 更新商铺信息
     * @param shop 商铺数据
     * @return 无
     */
    Result update(Shop shop);

    Result queryShopByType(Integer typeId, Integer current, Double x, Double y);
}
