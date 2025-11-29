package com.xuedongzhilian.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 个人成长数据实体类
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("tb_growth_data")
public class GrowthData implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 日期
     */
    private LocalDate date;

    /**
     * 智力值
     */
    private Integer intellectValue;

    /**
     * 体力值
     */
    private Integer physicalValue;

    /**
     * 自律值
     */
    private Integer disciplineValue;

    /**
     * 学习时长（分钟）
     */
    private Integer studyTime;

    /**
     * 跑步距离（公里）
     */
    private BigDecimal runningDistance;

    /**
     * 体重（kg）
     */
    private BigDecimal weight;

    /**
     * 身高（cm）
     */
    private BigDecimal height;

    /**
     * BMI值
     */
    private BigDecimal bmi;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}