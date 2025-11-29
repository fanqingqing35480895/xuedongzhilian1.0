package com.xuedongzhilian.service;

import com.xuedongzhilian.dto.Result;
import com.xuedongzhilian.entity.CheckIn;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 打卡记录服务接口
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
public interface ICheckInService extends IService<CheckIn> {

    /**
     * 获取用户连续打卡天数
     * @param userId 用户ID
     * @param type 打卡类型：1-学习，2-运动
     * @return 连续打卡天数
     */
    Result getCheckInStreak(Long userId, Integer type);
}