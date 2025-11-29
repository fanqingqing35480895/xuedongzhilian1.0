package com.xuedongzhilian.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 个人成长数据DTO
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
@Data
public class GrowthDataDTO {
    private Long id;
    private Long userId;
    private LocalDate date;
    private Integer intellectValue;
    private Integer physicalValue;
    private Integer disciplineValue;
    private Integer studyTime;
    private BigDecimal runningDistance;
    private BigDecimal weight;
    private BigDecimal height;
    private BigDecimal bmi;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}