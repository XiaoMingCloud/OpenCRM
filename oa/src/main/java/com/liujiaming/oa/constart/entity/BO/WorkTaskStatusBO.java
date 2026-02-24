package com.liujiaming.oa.constart.entity.BO;

import lombok.Data;

/**
 * @author liujiaming
 */
@Data
/** 任务状态参数 **/
public class WorkTaskStatusBO {

    /**
     * 任务id
     **/
    private Integer taskId;

    /**
     * 状态
     **/
    private Integer status;
}
