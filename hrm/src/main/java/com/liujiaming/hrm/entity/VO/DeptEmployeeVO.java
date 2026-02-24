package com.liujiaming.hrm.entity.VO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeptEmployeeVO {


    /**
     * 部门id
     **/
    private Integer deptId;

    /**
     * 父级ID 顶级部门为0
     **/
    private Integer pid;

    /**
     * 1 公司 2 部门
     **/
    private Integer deptType;

    /**
     * 部门名称
     **/
    private String name;

    /**
     * 部门编码
     **/
    private String code;

    /**
     * 在职人数
     **/
    private Integer allNum;

    /**
     * 是否有下级部门 0 否 1 是
     **/
    private Integer hasChildren;

    /**
     * 当前部门在职人数
     **/
    private Integer currentNum;

}
