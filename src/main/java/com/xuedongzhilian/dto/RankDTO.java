package com.xuedongzhilian.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * <p>
 * 段位体系DTO
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
@Data
public class RankDTO {
    private Long id;
    private Long userId;
    private Integer intellectValue;
    private Integer physicalValue;
    private Integer disciplineValue;
    private Integer totalValue;
    private String rankLevel;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}