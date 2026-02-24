package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 员工每月参保项目表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-27
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_insurance_month_emp_project_record")
/** HrmInsuranceMonthEmpProjectRecord对象 **/
public class HrmInsuranceMonthEmpProjectRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 参保项目记录id
     **/
    @TableId(value = "emp_project_record_id", type = IdType.AUTO)
    private Integer empProjectRecordId;

    /**
     * 参保员工记录id
     **/
    private Integer iEmpRecordId;

    /**
     * 项目id
     **/
    private Integer projectId;

    /**
     * 1 养老保险基数 2 医疗保险基数 3 失业保险基数 4 工伤保险基数 5 生育保险基数 6 补充大病医疗保险 7 补充养老保险 8 公积金
     **/
    private Integer type;

    /**
     * 项目名称
     **/
    private String projectName;

    /**
     * 默认基数
     **/
    private BigDecimal defaultAmount;

    /**
     * 公司比例
     **/
    private BigDecimal corporateProportion;

    /**
     * 个人比例
     **/
    private BigDecimal personalProportion;

    /**
     * 公司缴纳金额
     **/
    private BigDecimal corporateAmount;

    /**
     * 个人缴纳金额
     **/
    private BigDecimal personalAmount;


}
