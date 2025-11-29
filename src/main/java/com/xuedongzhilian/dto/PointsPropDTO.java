package com.xuedongzhilian.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * <p>
 * 积分道具DTO
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
@Data
public class PointsPropDTO {
    private Long id;
    private Long userId;
    private Integer points;
    private String propType;
    private String propName;
    private Integer quantity;
    private LocalDateTime expireTime;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}