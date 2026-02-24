package com.liujiaming.oa.entity.VO;

import lombok.Data;

/**
 * oa数量统计VO
 **/
@Data
public class OaBusinessNumVO {

    /**
     * 日志数量
     **/
    private Integer logNum;

    /**
     * 审批数量
     **/
    private Integer examineNum;

    /**
     * 任务数量
     **/
    private Integer taskNum;

    /**
     * 跟进数量
     **/
    private Integer activityNum;
}
