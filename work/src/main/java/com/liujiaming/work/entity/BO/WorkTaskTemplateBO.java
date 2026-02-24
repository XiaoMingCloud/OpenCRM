package com.liujiaming.work.entity.BO;

import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author liujiaming
 */

/**
 * 项目任务看板筛选信息
 **/
@Data
public class WorkTaskTemplateBO {
    /**
     * 项目id
     **/
    @NotNull
    private Integer workId;

    /**
     * 标签id数组
     **/
    private List<Integer> labelId;

    /**
     * 成员id数组
     **/
    private List<Long> mainUserId;

    /**
     * 截止时间类型
     **/
    private Integer stopTimeType;

    /**
     * 任务名称关键字
     **/
    private String taskName;

    /**
     * 1 手动 2 最近创建 3 最近截止 4 最近更新 5 最高优先级
     **/
    private Integer sort;

    /**
     * 已完成任务排序
     **/
    private Boolean completedTask;
}
