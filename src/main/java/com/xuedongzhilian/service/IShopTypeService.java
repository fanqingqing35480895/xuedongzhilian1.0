package com.xuedongzhilian.service;

import com.xuedongzhilian.dto.Result;
import com.xuedongzhilian.entity.ShopType;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 范晴晴
 * @since 2025-11-29
 */
public interface IShopTypeService extends IService<ShopType> {

    /**
     * 采用redis缓存进行查询功能
     *
     * 查询店铺类型列表
     * @return
     */
    Result queryTypeList();
}
