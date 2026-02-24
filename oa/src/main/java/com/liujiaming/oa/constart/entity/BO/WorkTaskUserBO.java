package com.liujiaming.oa.constart.entity.BO;

import lombok.Data;

/**
 * @author liujiaming
 */
@Data
/** 任务员工参数 **/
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
