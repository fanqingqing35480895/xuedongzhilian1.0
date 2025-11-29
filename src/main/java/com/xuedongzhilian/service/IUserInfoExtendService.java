package com.xuedongzhilian.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xuedongzhilian.dto.UserInfoExtendDTO;
import com.xuedongzhilian.entity.UserInfoExtend;

/**
 * <p>
 * 用户扩展信息服务类
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
public interface IUserInfoExtendService extends IService<UserInfoExtend> {

    /**
     * 获取用户扩展信息
     * @param userId 用户ID
     * @return 用户扩展信息DTO
     */
    UserInfoExtendDTO getUserInfoExtend(Long userId);

    /**
     * 更新用户扩展信息
     * @param userInfoExtendDTO 用户扩展信息DTO
     * @return 是否更新成功
     */
    boolean updateUserInfoExtend(UserInfoExtendDTO userInfoExtendDTO);

    /**
     * 初始化用户扩展信息
     * @param userId 用户ID
     * @return 是否初始化成功
     */
    boolean initUserInfoExtend(Long userId);
}