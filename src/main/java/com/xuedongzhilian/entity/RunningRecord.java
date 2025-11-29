package com.xuedongzhilian.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 跑步记录实体类
 * </p>
 *
 * @author 学动智联团队
 * @since 2025-10-14
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("tb_running_record")
public class RunningRecord implements Serializable {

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
     * 跑步距离（米）
     */
    private BigDecimal distance;

    /**
     * 跑步时长（秒）
     */
    private Integer duration;

    /**
     * 配速（分钟/公里）
     */
    private BigDecimal pace;

    /**
     * 消耗卡路里
     */
    private Integer calories;

    /**
     * 步数
     */
    private Integer stepCount;

    /**
     * 步长
     */
    private BigDecimal stepLength;

    /**
     * 开始时间
     */
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    private LocalDateTime endTime;

    /**
     * GPS轨迹
     */
    private String gpsTrack;

    /**
     * 难度等级：1-简单，2-中等，3-困难
     */
    private Integer difficulty;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}