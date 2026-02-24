package com.liujiaming.hrm.entity.VO;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class AppraisalEmployeeListVO {

    /**
     * 员工id
     **/
    private Integer employeeId;

    /**
     * 员工名称
     **/
    private String employeeName;

    /**
     * 手机号
     **/
    private String mobile;

    /**
     * 部门名称
     **/
    private String deptName;

    /**
     * 岗位
     **/
    private String post;

    /**
     * 员工状态 1正式 2试用  3实习 4兼职 5劳务 6顾问 7返聘 8外包
     **/
    private Integer employeeStatus;


    /**
     * 入职时间
     **/
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date becomeTime;

    /**
     * 已归档绩效
     **/
    private Integer apprailsaledCnt;

    /**
     * 进行中绩效
     **/
    private Integer apprailsalingCnt;

    /**
     * 最近绩效方案
     **/
    private String lastAppraisalName;

    /**
     * 最近绩效等级及分数
     **/
    private String lastAppraisalResult;

    private Integer isDel;
}
