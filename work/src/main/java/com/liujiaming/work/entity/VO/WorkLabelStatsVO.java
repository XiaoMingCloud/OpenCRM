package com.liujiaming.work.entity.VO;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author liujiaming
 */
@Data
@Accessors(chain = true)
/** 项目任务标签统计信息 **/
public class WorkLabelStatsVO {
    /**
     * 标签id
     **/
    private Integer labelId;

    /**
     * 标签名称
     **/
    private String name;

    /**
     * 标签颜色
     **/
    private String color;

    /**
     * 任务完成数
     **/
    private Integer complete;

    /**
     * 任务未完成数
     **/
    private Integer undone;
}
