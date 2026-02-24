package com.liujiaming.work.entity.BO;

import lombok.Data;

/**
 * @author liujiaming
 */

/**
 * 任务描述参数
 **/
@Data
public class WorkTaskDescriptionBO {

    /**
     * 任务id
     **/
    private Integer taskId;

    /**
     * 任务描述
     **/
    private String description;
}
