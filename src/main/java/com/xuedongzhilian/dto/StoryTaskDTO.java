package com.xuedongzhilian.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * <p>
 * 剧情任务DTO
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
@Data
public class StoryTaskDTO {
    private Long id;
    private Long userId;
    private String title;
    private String content;
    private Integer type;
    private Integer status;
    private Integer rewardPoints;
    private String rewardProps;
    private LocalDateTime createTime;
    private LocalDateTime completeTime;
    private LocalDateTime updateTime;
}