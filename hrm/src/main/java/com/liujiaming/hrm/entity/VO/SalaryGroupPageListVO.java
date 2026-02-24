package com.liujiaming.hrm.entity.VO;

import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
public class SalaryGroupPageListVO {

    /**
     * 薪资组id
     **/
    private Integer groupId;

    /**
     * 薪资组名称
     **/
    private String groupName;

    /**
     * 部门范围
     **/
    private List<SimpleHrmDeptVO> deptList;

    /**
     * 员工范围
     **/
    private List<SimpleHrmEmployeeVO> employeeList;

    /**
     * 月计薪标准
     **/
    private String salaryStandard;

    /**
     * 转正、调薪月规则
     **/
    private String changeRule;

    /**
     * 计税规则id
     **/
    private Integer ruleId;

    /**
     * 计税规则
     **/
    private String ruleName;

}
