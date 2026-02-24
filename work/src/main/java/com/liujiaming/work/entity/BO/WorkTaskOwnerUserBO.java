package com.liujiaming.work.entity.BO;

import lombok.Data;

/**
 * @author liujiaming
 */

/**
 * 任务参与人参数
 **/
@Data
public class WorkTaskOwnerUserBO {

    /**
     * 任务id
     **/
    private Integer taskId;

    /**
     * 参与人id
     **/
    private String ownerUserId;
}
