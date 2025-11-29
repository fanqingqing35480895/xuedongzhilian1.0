package com.xuedongzhilian.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * <p>
 * 学习计划DTO
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
@Data
public class StudyPlanDTO {
    private Long id;
    private Long userId;
    private String name;
    private String target;
    private Integer cycle;
    private String dailyTask;
    private Integer status;
    private Integer progress;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}