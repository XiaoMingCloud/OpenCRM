package com.liujiaming.work.entity.VO;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author liujiaming
 */
@Data
@Accessors(chain = true)
/** 项目任务统计 **/
public class WorkTaskStatsVO {

    /**
     * 任务总数
     **/
    private Integer allCount;

    /**
     * 任务完成数
     **/
    private Integer complete;

    /**
     * 任务完成率
     **/
    private String completionRate;

    /**
     * 任务未完成数
     **/
    private Integer unfinished;

    /**
     * 任务逾期数
     **/
    private Integer overdue;

    /**
     * 任务逾期率
     **/
    private String overdueRate;

    /**
     * 任务归档数
     **/
    private Integer archive;
}
