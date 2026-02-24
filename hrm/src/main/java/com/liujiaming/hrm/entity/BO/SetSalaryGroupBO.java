package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SetSalaryGroupBO {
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
    private List<Integer> deptIds;

    /**
     * 员工范围
     **/
    private List<Integer> employeeIds;

    /**
     * 计税规则id
     **/
    private Integer ruleId;
}
