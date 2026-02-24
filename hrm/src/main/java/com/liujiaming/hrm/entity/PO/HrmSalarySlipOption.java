package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 工资条工资项
 * </p>
 *
 * @author liujiaming
 * @since 2024-11-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_salary_slip_option")
/** HrmSalarySlipOption对象 **/
public class HrmSalarySlipOption implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 工资条id
     **/
    private Integer slipId;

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
     * 薪资项value
     **/
    private String value;

    /**
     * 备注
     **/
    private String remark;

    /**
     * 父级分类id
     **/
    private Integer pid;

    /**
     * 排序
     **/
    private Integer sort;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    @TableField(exist = false)
    @JsonInclude(value = JsonInclude.Include.NON_EMPTY)
    private List<HrmSalarySlipOption> optionList;


}
