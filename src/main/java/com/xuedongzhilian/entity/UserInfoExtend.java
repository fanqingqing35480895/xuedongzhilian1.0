package com.xuedongzhilian.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 用户扩展信息实体类（学动智联系统）
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("tb_user_info_extend")
public class UserInfoExtend implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键，用户id
     */
    @TableId(value = "user_id", type = IdType.AUTO)
    private Long userId;

    /**
     * 姓名
     */
    private String name;  // 修改字段名以匹配数据库表结构

    /**
     * 性别，0：男，1：女
     */
    private Integer gender;

    /**
     * 年龄
     */
    private Integer age;

    /**
     * 身高（cm）
     */
    private Integer height;

    /**
     * 体重（kg）
     */
    private Integer weight;

    /**
     * 学习领域
     */
    private String studyField;

    /**
     * 学习目标
     */
    private String studyGoal;

    /**
     * 学习难度偏好
     */
    private String studyDifficulty;

    /**
     * 运动类型偏好
     */
    private String sportPreference;

    /**
     * 运动强度偏好
     */
    private String sportIntensity;

    /**
     * 微信OpenID
     */
    private String wechatOpenId;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}