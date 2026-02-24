package com.liujiaming.hrm.entity.BO;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.liujiaming.core.entity.PageEntity;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
public class QueryCandidatePageListBO extends PageEntity {

    /**
     * 搜索关键字
     **/
    private String search;

    /**
     * 职位
     **/
    private Integer postId;

    /**
     * 招聘负责人
     **/
    private Integer ownerEmployeeId;

    /**
     * 性别 1 男 2 女
     **/
    private Integer sex;

    /**
     * 最小年龄
     **/
    private Integer minAge;

    /**
     * 最大年龄
     **/
    private Integer maxAge;

    /**
     * 最小工作年限
     **/
    private Integer minWorkTime;

    /**
     * 最大工作年限
     **/
    private Integer maxWorkTime;

    /**
     * 学历 1小学 2初中 3高中 4大专 5本科 6硕士 7博士
     **/
    private Integer education;

    /**
     * 毕业院校
     **/
    private String graduateSchool;

    /**
     * 最近工作单位
     **/
    private String latestWorkPlace;

    /**
     * 招聘渠道
     **/
    private Integer channelId;

    /**
     * 面试官id
     **/
    private Integer interviewEmployeeId;

    /**
     * 面试时间
     **/
    @JsonFormat(pattern = "yyyy-MM-dd")
    private List<Date> interviewTime;

    /**
     * 候选人状态
     **/
    private Integer status;

    /**
     * 创建人
     **/
    private Long createUserId;

    /**
     * 创建时间
     **/
    @JsonFormat(pattern = "yyyy-MM-dd")
    private List<Date> createTime;

    /**
     * 招聘动态 3待入职 4 已入职
     **/
    private Integer recruitSurvey;
}
