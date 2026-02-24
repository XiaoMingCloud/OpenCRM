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
 * 员工每月社保记录
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-27
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_insurance_month_emp_record")
/** HrmInsuranceMonthEmpRecord对象 **/
public class HrmInsuranceMonthEmpRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "i_emp_record_id", type = IdType.AUTO)
    private Integer iEmpRecordId;

    /**
     * 每月生成社保id
     **/
    private Integer iRecordId;

    /**
     * 员工id
     **/
    private Integer employeeId;

    /**
     * 社保方案id
     **/
    private Integer schemeId;

    /**
     * 年
     **/
    private Integer year;

    /**
     * 月
     **/
    private Integer month;

    /**
     * 个人社保金额
     **/
    private BigDecimal personalInsuranceAmount;

    /**
     * 个人公积金金额
     **/
    private BigDecimal personalProvidentFundAmount;

    /**
     * 公司社保金额
     **/
    private BigDecimal corporateInsuranceAmount;

    /**
     * 公司社保金额
     **/
    private BigDecimal corporateProvidentFundAmount;

    /**
     * 0 停保 1 正常
     **/
    private Integer status;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;


}
