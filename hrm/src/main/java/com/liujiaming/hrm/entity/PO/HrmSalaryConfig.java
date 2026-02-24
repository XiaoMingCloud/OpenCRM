package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 薪资初始配置
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-26
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_salary_config")
/** HrmSalaryConfig对象 **/
public class HrmSalaryConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "config_id", type = IdType.AUTO)
    private Integer configId;

    /**
     * 计薪周期开始日
     **/
    private Integer salaryCycleStartDay;

    /**
     * 计薪周期结束日
     **/
    private Integer salaryCycleEndDay;

    /**
     * 发薪日期类型 1 当月 2 次月
     **/
    private Integer payType;

    /**
     * 发薪日期
     **/
    private Integer payDay;

    /**
     * 对应社保自然月 0上月 1当月 2次月
     **/
    private Integer socialSecurityMonthType;

    /**
     * 薪酬起始月份（例2020.05）
     **/
    private String salaryStartMonth;

    /**
     * 社保开始月（例2020.05）
     **/
    private String socialSecurityStartMonth;

    /**
     * 最新的社保年
     **/
    @TableField(exist = false)
    private Integer lastSocialSecurityYear;

    /**
     * 最新的薪资年
     **/
    @TableField(exist = false)
    private Integer lastSalaryYear;

    /**
     * 最新的薪资月
     **/
    @TableField(exist = false)
    private Integer lastSalaryMonth;

    /**
     * 最新的工资条发放记录日期
     **/
    @TableField(exist = false)
    private String lastSalarySlipMonth;


}
