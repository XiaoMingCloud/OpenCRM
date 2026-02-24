package com.liujiaming.oa.constart.entity.BO;

import lombok.Data;

/**
 * @author liujiaming
 */
@Data
/** 任务标签信息 **/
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
