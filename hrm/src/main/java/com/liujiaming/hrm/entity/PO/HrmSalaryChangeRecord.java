package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 定薪调薪记录表
 * </p>
 *
 * @author liujiaming
 * @since 2024-11-05
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_salary_change_record")
/** HrmSalaryChangeRecord对象 **/
public class HrmSalaryChangeRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 员工id
     **/
    private Integer employeeId;

    /**
     * 记录类型 1 定薪 2 调薪
     **/
    private Integer recordType;

    /**
     * 调薪原因 0 入职定薪 1 入职核定 2 转正 3 晋升 4 调动 5 年中调薪 6 年度调薪 7 特别调薪 8 其他
     **/
    private Integer changeReason;

    /**
     * 生效时间
     **/
    private Date enableDate;

    /**
     * 试用期调整前工资
     **/
    private String proBeforeSum;

    /**
     * 试用期调整后工资
     **/
    private String proAfterSum;

    /**
     * 试用期工资明细
     **/
    private String proSalary;

    /**
     * 正式调整前工资 json
     **/
    private String beforeSum;

    /**
     * 正式调整后工资
     **/
    private String afterSum;

    /**
     * 正式工资明细 json
     **/
    private String salary;

    /**
     * 状态 0 未生效 1 已生效 2 已取消
     **/
    private Integer status;

    /**
     * 员工状态
     **/
    private Integer employeeStatus;

    /**
     * 备注
     **/
    private String remarks;

    /**
     * 调整前总工资
     **/
    private String beforeTotal;

    /**
     * 调整后总工资
     **/
    private String afterTotal;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;


}
