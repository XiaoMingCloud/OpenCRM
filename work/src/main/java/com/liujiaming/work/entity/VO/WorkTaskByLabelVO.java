package com.liujiaming.work.entity.VO;

import lombok.Data;

import java.util.List;

/**
 * @author liujiaming
 */
@Data
/** 根据标签分类项目任务列表信息 **/
public class WorkTaskByLabelVO {
    /**
     * 项目id
     **/
    private Integer workId;

    /**
     * 项目名称
     **/
    private String name;

    /**
     * 项目颜色
     **/
    private String color;

    /**
     * 任务列表
     **/
    private List<TaskInfoVO> list;
}
