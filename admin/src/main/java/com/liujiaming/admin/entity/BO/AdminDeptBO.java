package com.liujiaming.admin.entity.BO;

import lombok.Data;
import lombok.ToString;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * 新增修改部门用的
 *
 * @author liujiaming
 */
@Data
@ToString
/** 部门编辑对象 **/
public class AdminDeptBO {

    /**
     * 部门ID
     **/
    private Integer deptId;

    /**
     * 上级部门ID，0为最上级
     **/
    @NotNull
    private Integer pid;

    /**
     * 部门名称
     **/
    @NotNull
    @Size(max = 20)
    private String name;

    /**
     * 部门负责人
     **/
    private Long ownerUserId;
}
