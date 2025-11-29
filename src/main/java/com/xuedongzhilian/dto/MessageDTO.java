package com.xuedongzhilian.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * <p>
 * 消息推送DTO
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
@Data
public class MessageDTO {
    private Long id;
    private Long userId;
    private Integer type;
    private String title;
    private String content;
    private Integer isRead;
    private LocalDateTime createTime;
    private LocalDateTime readTime;
    private LocalDateTime updateTime;
}