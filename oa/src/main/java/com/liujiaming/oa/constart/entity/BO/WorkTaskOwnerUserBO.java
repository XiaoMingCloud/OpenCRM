package com.liujiaming.oa.constart.entity.BO;

import lombok.Data;

/**
 * @author liujiaming
 */
@Data
/** 任务参与人参数 **/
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
