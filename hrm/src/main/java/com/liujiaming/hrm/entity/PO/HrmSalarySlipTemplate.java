package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 工资表模板
 * </p>
 *
 * @author liujiaming
 * @since 2024-11-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_salary_slip_template")
/** HrmSalarySlipTemplate对象 **/
public class HrmSalarySlipTemplate implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 模板名称
     **/
    private String templateName;

    /**
     * 是否隐藏空的工资项 0 不隐藏 1 隐藏
     **/
    private Integer hideEmpty;

    /**
     * 是否是默认模板项 0 否 1 是
     **/
    private Integer defaultOption;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;


}
