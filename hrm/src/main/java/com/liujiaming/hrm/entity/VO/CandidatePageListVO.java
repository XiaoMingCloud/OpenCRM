package com.liujiaming.hrm.entity.VO;

import com.liujiaming.hrm.entity.PO.HrmRecruitCandidate;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class CandidatePageListVO extends HrmRecruitCandidate {

    /**
     * 创建人
     **/
    private String createUserName;

    /**
     * 面试官
     **/
    private String interviewEmployeeName;

    /**
     * 其他面试官
     **/
    private String otherInterviewEmployeeName;
    /**
     * 面试官id
     **/
    private Integer interviewEmployeeId;

    /**
     * 其他面试官
     **/
    private String otherInterviewEmployeeIds;
    /**
     * 面试方式 1现场面试 2电话面试 3视频面试
     **/
    private Integer interviewType;

    /**
     * 员工id
     **/
    private Integer employeeId;

    /**
     * 面试时间
     **/
    private Date interviewTime;

    /**
     * 招聘负责人
     **/
    private String ownerEmployeeName;

    /**
     * 职位状态
     **/
    private Integer postStatus;

    private Integer deptId;

    private String deptName;

    /**
     * 面试结果 1面试未完成 2面试通过 3面试未通过 4 面试取消
     **/
    private Integer interviewResult;
}
