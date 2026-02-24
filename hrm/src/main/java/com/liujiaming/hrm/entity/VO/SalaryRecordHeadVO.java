package com.liujiaming.hrm.entity.VO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
/** 定薪调薪详情头部数据 **/
public class SalaryRecordHeadVO {

    /**
     * 员工id
     **/
    private Integer employeeId;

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
     * 员工状态 1正式 2试用  3实习 4兼职 5劳务 6顾问 7返聘 8外包
     **/
    private Integer employeeStatus;


}
