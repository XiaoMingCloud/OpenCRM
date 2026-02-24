package com.liujiaming.hrm.entity.VO;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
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
     * 父级组织
     **/
    private String pName;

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
     * 部门负责人ID
     **/
    private Integer mainEmployeeId;

    /**
     * 分管领导
     **/
    private Integer leaderEmployeeId;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;


    /**
     * 分管领导
     **/
    private String leadEmployeeName;

    /**
     * 部门负责人
     **/
    private String mainEmployeeName;

    /**
     * 在职人数
     **/
    private Integer allNum;

    /**
     * 全职人数
     **/
    private Integer fullTimeNum;

    /**
     * 非全职人数
     **/
    private Integer nuFullTimeNum;

    /**
     * 本部门在职人数
     **/
    private Integer myAllNum;

    /**
     * 本部门全职人数
     **/
    private Integer myFullTimeNum;

    /**
     * 本部门非全职人数
     **/
    private Integer myNuFullTimeNum;

    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<DeptVO> children;

}
