package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 薪资组
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-26
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_salary_group")
/** HrmSalaryGroup对象 **/
public class HrmSalaryGroup implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 薪资组id
     **/
    @TableId(value = "group_id", type = IdType.AUTO)
    private Integer groupId;

    /**
     * 薪资组名称
     **/
    private String groupName;

    /**
     * 部门范围
     **/
    private String deptIds;

    /**
     * 员工范围
     **/
    private String employeeIds;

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

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;


}
