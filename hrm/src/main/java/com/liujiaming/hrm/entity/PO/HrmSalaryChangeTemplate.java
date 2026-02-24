package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 调薪模板
 * </p>
 *
 * @author liujiaming
 * @since 2024-11-05
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_salary_change_template")
/** HrmSalaryChangeTemplate对象 **/
public class HrmSalaryChangeTemplate implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 模板名称
     **/
    private String templateName;

    /**
     * 是否默认 0 否 1 是
     **/
    private Integer isDefault;

    private String value;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;


}
