package com.liujiaming.oa.constart.entity.BO;

import lombok.Data;

/**
 * @author liujiaming
 */
@Data
/** 任务优先级参数 **/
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
