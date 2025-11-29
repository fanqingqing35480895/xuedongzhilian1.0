package com.xuedongzhilian.service.impl;

import com.xuedongzhilian.dto.Result;
import com.xuedongzhilian.entity.UserInfo;
import com.xuedongzhilian.mapper.UserInfoMapper;
import com.xuedongzhilian.service.IUserInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpSession;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 范晴晴
 * @since 2025-11-29
 */
@Service
public class UserInfoServiceImpl extends ServiceImpl<UserInfoMapper, UserInfo> implements IUserInfoService {

}
