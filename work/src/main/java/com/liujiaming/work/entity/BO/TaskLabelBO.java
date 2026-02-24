package com.liujiaming.work.entity.BO;

import lombok.Data;

/**
 * @author liujiaming
 */

/**
 * 任务标签信息
 **/
@Data
public class TaskLabelBO {
    /**
     * 任务id
     **/
    private Integer taskId;

    /**
     * 标签id
     **/
    private Integer labelId;

    /**
     * 标签名称
     **/
    private String labelName;

    /**
     * 标签颜色
     **/
    private String color;
}
