package com.xuedongzhilian.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 打卡记录DTO
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
@Data
public class CheckInDTO {
    private Long id;
    private Long userId;
    private Integer type;
    private String content;
    private String images;
    private LocalDate checkInDate;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}