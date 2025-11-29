package com.xuedongzhilian.service;

import com.xuedongzhilian.dto.Result;

/**
 * <p>
 * 排行榜服务接口
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
public interface IRankingService {

    /**
     * 获取打卡排行榜
     * @param type 打卡类型：1-学习，2-运动
     * @param days 天数范围
     * @return 排行榜结果
     */
    Result getCheckInRanking(Integer type, Integer days);

    /**
     * 获取段位排行榜
     * @return 段位排行榜结果
     */
    Result getRankRanking();
}