package com.xuedongzhilian.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * <p>
 * 试卷练习DTO
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
@Data
public class ExamPaperDTO {
    private Long id;
    private Long userId;
    private String title;
    private String type;
    private Integer difficulty;
    private Integer totalScore;
    private Integer actualScore;
    private Integer timeLimit;
    private Integer usedTime;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime startTime;
    private LocalDateTime finishTime;
    private LocalDateTime updateTime;
}