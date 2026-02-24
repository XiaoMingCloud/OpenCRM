package com.liujiaming.oa.constart.entity.BO;

import lombok.Data;

/**
 * @author liujiaming
 */
@Data
/** 任务描述参数 **/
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
