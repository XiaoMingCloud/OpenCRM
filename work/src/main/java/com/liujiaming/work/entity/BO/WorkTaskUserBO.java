package com.liujiaming.work.entity.BO;

import lombok.Data;

/**
 * @author liujiaming
 */

/**
 * 任务员工参数
 **/
@Data
public class WorkTaskUserBO {

    /**
     * 任务id
     **/
    private Integer taskId;

    /**
     * 员工id
     **/
    private Long userId;
}
