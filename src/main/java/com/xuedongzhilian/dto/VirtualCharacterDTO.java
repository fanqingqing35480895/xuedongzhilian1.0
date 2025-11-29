package com.xuedongzhilian.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * <p>
 * 虚拟形象DTO
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
@Data
public class VirtualCharacterDTO {
    private Long id;
    private Long userId;
    private String name;
    private String type;
    private Integer level;
    private Integer experience;
    private Integer mood;
    private Integer energy;
    private String clothes;
    private String food;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}