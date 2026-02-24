package com.liujiaming.work.entity.BO;

import lombok.Data;

import java.util.List;

/**
 * @author liujiaming
 * @date 2024/11/6
 */

/**
 * 项目查询参数
 **/
@Data
public class WorkTaskQueryBO {

    /**
     * 项目名称
     **/
    private String name;

    /**
     * 成员id列表
     **/
    private List<Long> userIdList;

    /**
     * 项目id列表
     **/
    private List<Integer> workIdList;

    /**
     * 标签id列表
     **/
    private List<Integer> labelIdList;

    /**
     * 项目排序：1 最早创建 2 最近创建 3 最近更新
     **/
    private Integer workSort;

    /**
     * 任务排序：1 最近创建 2 最近截止 3 最近更新 4 最高优先级
     **/
    private Integer sort;

    /**
     * 1 今天 2 上周 3 上月 4 去年 5 自定义时间
     **/
    private Integer type;

    /**
     * 开始时间
     **/
    private String startTime;

    /**
     * 结束时间
     **/
    private String endTime;
}
