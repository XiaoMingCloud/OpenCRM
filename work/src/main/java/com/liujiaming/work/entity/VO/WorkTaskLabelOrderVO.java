package com.liujiaming.work.entity.VO;

import lombok.Data;

/**
 * @author liujiaming
 */
@Data
/** 任务标签排序信息 **/
public class WorkTaskLabelOrderVO {
    /**
     * 标签id
     **/
    private Integer labelId;

    /**
     * 标签名
     **/
    private String name;

    /**
     * 排序
     **/
    private Integer orderNum;

    /**
     * 颜色
     **/
    private String color;
}
