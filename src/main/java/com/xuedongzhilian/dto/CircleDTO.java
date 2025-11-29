package com.xuedongzhilian.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * <p>
 * 圈子DTO
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
@Data
public class CircleDTO {
    private Long id;
    private String name;
    private String description;
    private String coverImage;
    private Integer memberCount;
    private Integer postCount;
    private Long creatorId;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}