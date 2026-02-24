package com.liujiaming.work.entity.BO;

import lombok.Data;

/**
 * @author liujiaming
 */

/**
 * 任务移除标签参数
 **/
@Data
public class WorkTaskLabelBO {

    /**
     * 标签id
     **/
    private Integer labelId;

    /**
     * 任务id
     **/
    private Integer taskId;

    /**
     * 标签名称
     **/
    private String labelName;

    /**
     * 颜色
     **/
    private String color;
}
