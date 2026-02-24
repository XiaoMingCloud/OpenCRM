package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 发工资条记录
 * </p>
 *
 * @author liujiaming
 * @since 2024-11-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_salary_slip_record")
/** HrmSalarySlipRecord对象 **/
public class HrmSalarySlipRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 每月薪资记录id
     **/
    private Integer sRecordId;

    /**
     * 薪资表总人数
     **/
    private Integer salaryNum;

    /**
     * 发放人数
     **/
    private Integer payNum;

    private Integer year;

    private Integer month;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;


}
