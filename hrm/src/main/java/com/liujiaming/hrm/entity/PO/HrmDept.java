package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 部门表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_dept")
/** HrmDept对象 **/
public class HrmDept implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "dept_id", type = IdType.AUTO)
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


}
