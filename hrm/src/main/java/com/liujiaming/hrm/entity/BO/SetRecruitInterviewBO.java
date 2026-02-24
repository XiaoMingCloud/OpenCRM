package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
public class SetRecruitInterviewBO {

    /**
     * 面试id
     **/
    private Integer interviewId;

    /**
     * 候选人id(单个需要)
     **/
    private Integer candidateId;

    /**
     * 候选人id列表(批量需要)
     **/
    private List<Integer> candidateIds;

    /**
     * 面试方式 1现场面试 2电话面试 3视频面试
     **/
    private Integer type;

    /**
     * 面试官id
     **/
    private Integer interviewEmployeeId;

    /**
     * 其他面试官
     **/
    private List<Integer> otherInterviewEmployeeIds;

    /**
     * 面试时间
     **/
    private Date interviewTime;

    /**
     * 面试地址
     **/
    private String address;
}
