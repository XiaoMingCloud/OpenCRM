package com.liujiaming.work.entity.VO;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author liujiaming
 */
@Data
@Accessors(chain = true)
/** 项目任务看板任务列表信息 **/
public class WorkTaskTemplateClassVO {

    /**
     * 任务列表id
     **/
    private Integer classId;

    /**
     * 任务列表名称
     **/
    private String className;

    /**
     * 列表内任务总数
     **/
    private Integer count;

    /**
     * 任务列表
     **/
    private List<TaskInfoVO> list;
}
