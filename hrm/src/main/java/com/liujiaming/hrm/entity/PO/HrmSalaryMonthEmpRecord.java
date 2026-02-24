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
 * 员工每月薪资记录
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-26
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_salary_month_emp_record")
/** HrmSalaryMonthEmpRecord对象 **/
public class HrmSalaryMonthEmpRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "s_emp_record_id", type = IdType.AUTO)
    private Integer sEmpRecordId;

    /**
     * 每月生成薪资id
     **/
    private Integer sRecordId;

    /**
     * 员工id
     **/
    private Integer employeeId;

    /**
     * 实际计薪时长
     **/
    private BigDecimal actualWorkDay;

    /**
     * 月计薪时长
     **/
    private BigDecimal needWorkDay;

    /**
     * 年
     **/
    private Integer year;

    /**
     * 月
     **/
    private Integer month;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;


}
