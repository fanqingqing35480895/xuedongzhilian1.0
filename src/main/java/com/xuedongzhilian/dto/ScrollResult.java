package com.xuedongzhilian.dto;

import lombok.Data;

import java.util.List;

@Data
public class ScrollResult {
    /**
     * 集合
     */
    private List<?> list;
    /**
     * 最小时间戳
     */
    private Long minTime;
    /**
     * 偏移量
     */
    private Integer offset;
}
