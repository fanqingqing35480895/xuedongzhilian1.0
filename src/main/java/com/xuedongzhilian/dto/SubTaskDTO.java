package com.xuedongzhilian.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 支线任务DTO
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
@Data
public class SubTaskDTO {
    private Long id;
    private Long userId;
    private String title;
    private String description;
    private Integer type;
    private Integer points;
    private Integer status;
    private LocalDate dueDate;
    private LocalDateTime completeTime;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}