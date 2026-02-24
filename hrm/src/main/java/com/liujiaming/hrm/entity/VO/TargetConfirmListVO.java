package com.liujiaming.hrm.entity.VO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TargetConfirmListVO {

    /**
     * 员工绩效id
     **/
    private Integer employeeAppraisalId;

    /**
     * 绩效id
     **/
    private Integer appraisalId;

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
     * 部门
     **/
    private String deptName;

    /**
     * 考核名称
     **/
    private String appraisalName;


}
