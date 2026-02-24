package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * 工资条
 * </p>
 *
 * @author liujiaming
 * @since 2024-11-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_salary_slip")
/** HrmSalarySlip对象 **/
public class HrmSalarySlip implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 工资条发放记录id
     **/
    private Integer recordId;

    private Integer sEmpRecordId;

    /**
     * 员工id
     **/
    private Integer employeeId;

    private Integer year;

    private Integer month;

    /**
     * 查看状态 0 未读 1 已读
     **/
    private Integer readStatus;

    /**
     * 实发工资
     **/
    private BigDecimal realSalary;

    /**
     * 备注
     **/
    private String remarks;

    /**
     * 发放时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;


}
