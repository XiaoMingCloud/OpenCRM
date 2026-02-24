package com.liujiaming.hrm.entity.VO;

import com.liujiaming.hrm.entity.PO.HrmRecruitPost;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RecruitPostVO extends HrmRecruitPost {


    /**
     * 已入职人数
     **/
    private Integer hasEntryNum;

    /**
     * 招聘进度
     **/
    private String recruitSchedule;

    /**
     * 职位类型名称
     **/
    private String postTypeName;

    /**
     * 负责人
     **/
    private String ownerEmployeeName;

    /**
     * 面试官
     **/
    private String interviewEmployeeName;
}
