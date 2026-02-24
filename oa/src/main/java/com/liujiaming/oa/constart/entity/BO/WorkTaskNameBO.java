package com.liujiaming.oa.constart.entity.BO;

import lombok.Data;

/**
 * @author liujiaming
 */
@Data
/** 任务标题参数 **/
public class WorkTaskNameBO {

    /**
     * 任务id
     **/
    private Integer taskId;

    /**
     * 任务名称
     **/
    private String name;
}
