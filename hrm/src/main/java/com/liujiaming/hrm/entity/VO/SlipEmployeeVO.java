package com.liujiaming.hrm.entity.VO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SlipEmployeeVO {

    /**
     * 员工薪资记录id
     **/
    private Integer sEmpRecordId;

    /**
     * 员工id
     **/
    private Integer employeeId;

    /**
     * 工号
     **/
    private String jobNumber;

    /**
     * 员工名称
     **/
    private String employeeName;

    /**
     * 部门名称
     **/
    private String deptName;

    /**
     * 岗位
     **/
    private String post;

    /**
     * 手机号
     **/
    private String mobile;

    /**
     * 发送状态 0 未发送 1 已发送
     **/
    private Integer sendStatus;

}
