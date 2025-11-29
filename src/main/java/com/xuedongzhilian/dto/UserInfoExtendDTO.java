package com.xuedongzhilian.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * <p>
 * 用户扩展信息DTO（学动智联系统）
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
@Data
public class UserInfoExtendDTO {
    private Long userId;
    private String realName;
    private Integer gender;
    private Integer age;
    private Integer height;
    private Integer weight;
    private String studyField;
    private String studyGoal;
    private String studyDifficulty;
    private String sportPreference;
    private String sportIntensity;
    private String wechatOpenId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}