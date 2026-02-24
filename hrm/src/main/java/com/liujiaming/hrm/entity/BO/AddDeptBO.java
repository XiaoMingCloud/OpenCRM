package com.liujiaming.hrm.entity.BO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
/** 部门添加对象 **/
public class AddDeptBO {

    @TableId(value = "dept_id", type = IdType.AUTO)
    private Integer deptId;

    /**
     * 父级ID 顶级部门为0
     **/
    private Integer pid;

    /**
     * 部门类型 1 公司 2 部门
     **/
    @NotNull(message = "部门类型不能为空")
    private Integer deptType;

    /**
     * 部门名称
     **/
    @NotBlank(message = "部门名称不能为空")
    private String name;

    /**
     * 部门编码
     **/
    @NotBlank(message = "部门编码不能为空")
    private String code;

    /**
     * 部门负责人ID
     **/
    private Integer mainEmployeeId;

    /**
     * 分管领导
     **/
    private Integer leaderEmployeeId;

}
