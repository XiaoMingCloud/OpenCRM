package com.liujiaming.work.entity.VO;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author liujiaming
 */
@Data
@Accessors(chain = true)
/** 项目任务看板负责人信息 **/
public class WorkTaskTemplateUserVO {
    /**
     * 负责人id
     **/
    private Long userId;

    /**
     * 负责人名称
     **/
    private String realname;

    /**
     * 头像
     **/
    private String img;

    /**
     * 列表内任务总数
     **/
    private Integer count;

    /**
     * 任务列表
     **/
    private List<TaskInfoVO> list;
}
