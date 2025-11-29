package com.xuedongzhilian.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 目标管理DTO
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
@Data
public class GoalDTO {
    private Long id;
    private Long userId;
    private String title;
    private String description;
    private Integer type;
    private Integer status;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal progress;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}