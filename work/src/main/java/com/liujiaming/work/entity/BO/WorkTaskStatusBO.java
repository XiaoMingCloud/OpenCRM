package com.liujiaming.work.entity.BO;

import lombok.Data;

/**
 * @author liujiaming
 */

/**
 * 任务状态参数
 **/
@Data
public class WorkTaskStatusBO {

    /**
     * 任务id
     **/
    private Integer taskId;

    /**
     * 状态1未完成 5完成
     **/
    private Integer status;
}
