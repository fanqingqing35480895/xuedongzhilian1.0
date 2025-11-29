package com.xuedongzhilian.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 跑步记录DTO
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
@Data
public class RunningRecordDTO {
    private Long id;
    private Long userId;
    private BigDecimal distance;
    private Integer duration;
    private BigDecimal pace;
    private Integer calories;
    private Integer stepCount;
    private BigDecimal stepLength;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String gpsTrack;
    private Integer difficulty;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}