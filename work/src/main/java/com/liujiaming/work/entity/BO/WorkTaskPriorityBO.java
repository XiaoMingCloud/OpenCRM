package com.liujiaming.work.entity.BO;

import lombok.Data;

/**
 * @author liujiaming
 */

/**
 * 任务优先级参数
 **/
@Data
public class WorkTaskPriorityBO {

    /**
     * 任务id
     **/
    private Integer taskId;

    /**
     * 优先级
     **/
    private Integer priority;
}
