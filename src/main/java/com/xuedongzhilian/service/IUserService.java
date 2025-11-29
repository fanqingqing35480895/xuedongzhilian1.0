package com.xuedongzhilian.service;

import com.xuedongzhilian.dto.Result;
import com.xuedongzhilian.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;

import javax.servlet.http.HttpSession;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 范晴晴
 * @since 2025-11-29
 */
public interface IUserService extends IService<User> {

    Result sign();

    Result signCount();
}