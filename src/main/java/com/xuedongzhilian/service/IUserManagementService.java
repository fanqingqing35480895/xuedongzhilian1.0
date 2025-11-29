package com.xuedongzhilian.service;

import com.xuedongzhilian.dto.Result;
import com.xuedongzhilian.dto.UserInfoExtendDTO;

import javax.servlet.http.HttpSession;

/**
 * <p>
 * 用户管理服务类（学动智联系统）
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
public interface IUserManagementService {

    /**
     * 微信快捷登录
     * @param code 微信授权码
     * @param session HttpSession
     * @return 登录结果
     */
    Result wechatLogin(String code, HttpSession session);

    /**
     * 获取当前登录用户的扩展信息
     * @param userId 用户ID
     * @return 用户扩展信息
     */
    UserInfoExtendDTO getUserInfoExtend(Long userId);

    /**
     * 更新用户扩展信息
     * @param userId 用户ID
     * @param userInfoExtendDTO 用户扩展信息DTO
     * @return 更新结果
     */
    Result updateUserInfoExtend(Long userId, UserInfoExtendDTO userInfoExtendDTO);
}