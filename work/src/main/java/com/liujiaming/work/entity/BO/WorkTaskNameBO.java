package com.liujiaming.work.entity.BO;

import lombok.Data;

import java.util.List;

/**
 * @author liujiaming
 */

/**
 * 任务标题参数
 **/
@Data
public class WorkTaskNameBO {

    /**
     * 任务id
     **/
    private Integer taskId;

    /**
     * 任务名称
     **/
    private String name;

    /**
     * 1 手动 2 最近创建 3 最近截止 4 最近更新 5 最高优先级
     **/
    private Integer sort;

    /**
     * 已完成任务排序
     **/
    private Boolean completedTask;

    /**
     * 成员id列表
     **/
    private List<Integer> userIdList;

    /**
     * 截止时间类型
     **/
    private Integer stopTimeType;

    /**
     * 项目id列表
     **/
    private List<Integer> workIdList;

    /**
     * 标签id列表
     **/
    private List<Integer> labelIdList;
}
