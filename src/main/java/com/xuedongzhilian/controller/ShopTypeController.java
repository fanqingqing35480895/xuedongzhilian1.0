package com.xuedongzhilian.controller;


import com.xuedongzhilian.dto.Result;
import com.xuedongzhilian.entity.ShopType;
import com.xuedongzhilian.service.IShopTypeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author 范晴晴
 * @since 2025-11-29
 */
@RestController
@RequestMapping("/shop-type")
public class ShopTypeController {
    @Resource
    private IShopTypeService typeService;

    /**
     * 采用redis缓存进行查询功能
     *
     * 查询店铺类型列表
     * @return
     */
    @GetMapping("list")
    public Result queryTypeList() {
//        List<ShopType> typeList = typeService
//                .query().orderByAsc("sort").list();
//        return Result.ok(typeList);
        return typeService.queryTypeList();
    }
}
