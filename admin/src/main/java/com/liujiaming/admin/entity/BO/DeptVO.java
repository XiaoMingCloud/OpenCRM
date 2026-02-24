package com.liujiaming.admin.entity.BO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeptVO {


    /**
     * 部门id
     **/
    private Integer deptId;

    /**
     * 父级ID 顶级部门为0
     **/
    private Integer pid;

    /**
     * 部门名称
     **/
    private String name;

    /**
     * 当前部门在职人数
     **/
    private Integer currentNum;

    /**
     * 在职人数
     **/
    private Integer allNum;

    /**
     * 是否有下级部门 0 否 1 是
     **/
    private Integer hasChildren;

    /**
     * 部门负责人
     **/
    private Long ownerUserId;

}
