package com.xuedongzhilian.service;

import com.xuedongzhilian.dto.Result;

/**
 * <p>
 * 智能推荐服务接口
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
public interface IRecommendationService {

    /**
     * 获取学习方案推荐
     * @param userId 用户ID
     * @return 推荐结果
     */
    Result getStudyRecommendations(Long userId);

    /**
     * 获取运动方案推荐
     * @param userId 用户ID
     * @return 推荐结果
     */
    Result getSportRecommendations(Long userId);

    /**
     * 获取内容推荐
     * @param userId 用户ID
     * @return 推荐结果
     */
    Result getContentRecommendations(Long userId);
}