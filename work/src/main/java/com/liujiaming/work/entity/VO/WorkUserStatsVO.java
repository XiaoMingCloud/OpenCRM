package com.liujiaming.work.entity.VO;

import lombok.Data;

/**
 * @author liujiaming
 */
@Data
/** 项目成员任务统计信息 **/
public class WorkUserStatsVO {
    /**
     * 员工id
     **/
    private Long userId;

    /**
     * 员工姓名
     **/
    private String realname;

    /**
     * 员工头像
     **/
    private String img;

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
    private Integer overdueRate;

    /**
     * 任务归档数
     **/
    private Integer archive;
}
