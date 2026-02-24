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
 * 计税规则
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-26
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_salary_tax_rule")
/** HrmSalaryTaxRule对象 **/
public class HrmSalaryTaxRule implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "rule_id", type = IdType.AUTO)
    /** 计税规则id **/
    private Integer ruleId;

    /**
     * 规则名称
     **/
    private String ruleName;

    /**
     * 个税类型 1 工资薪金所得税 2 劳务报酬所得税 3 不计税
     **/
    private Integer taxType;

    /**
     * 是否计税 0 否 1 是
     **/
    private Integer isTax;

    /**
     * 起征点
     **/
    private Integer markingPoint;

    /**
     * 个税结果(保留小数点)
     **/
    private Integer decimalPoint;

    /**
     * 计税周期类型 1 上年12月到今年11月（对应的工资发放方式为次月发上月工资） 2 今年1月到12月（对应的工资发放方式为当月发当月工资）
     **/
    private Integer cycleType;


    /**
     * 使用的薪资组
     **/
    @TableField(exist = false)
    private Integer salaryGroupCount;


}
