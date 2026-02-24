package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 工资条模板项
 * </p>
 *
 * @author liujiaming
 * @since 2024-11-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_salary_slip_template_option")
/** HrmSalarySlipTemplateOption对象 **/
public class HrmSalarySlipTemplateOption implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 模板id
     **/
    private Integer templateId;

    /**
     * 薪资项名称
     **/
    private String name;

    /**
     * 选项类型 1 分类 2 薪资项
     **/
    private Integer type;

    /**
     * 薪资项code
     **/
    private Integer code;

    /**
     * 备注
     **/
    private String remark;

    /**
     * 父级分类id
     **/
    private Integer pid;

    /**
     * 是否隐藏 0 否 1 是
     **/
    private Integer isHide;

    /**
     * 排序
     **/
    private Integer sort;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    @TableField(exist = false)
    private List<HrmSalarySlipTemplateOption> optionList;


}
