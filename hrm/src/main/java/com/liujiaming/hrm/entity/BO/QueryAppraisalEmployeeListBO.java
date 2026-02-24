package com.liujiaming.hrm.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class QueryAppraisalEmployeeListBO extends PageEntity {

    /**
     * 员工名称
     **/
    private String employeeName;

    /**
     * 手机号
     **/
    private String mobile;

    /**
     * 员工状态 1正式 2试用  3实习 4兼职 5劳务 6顾问 7返聘 8外包
     **/
    private Integer employeeStatus;

    /**
     * 部门
     **/
    private Integer deptId;
}
