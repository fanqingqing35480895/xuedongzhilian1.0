package com.xuedongzhilian.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * <p>
 * 单词学习DTO
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
@Data
public class WordStudyDTO {
    private Long id;
    private Long userId;
    private String word;
    private String phonetic;
    private String meaning;
    private String example;
    private Integer difficulty;
    private Integer isMastered;
    private Integer studyCount;
    private Integer errorCount;
    private LocalDateTime lastStudyTime;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}