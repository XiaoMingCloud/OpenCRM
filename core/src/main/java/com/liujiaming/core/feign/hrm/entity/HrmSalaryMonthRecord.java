package com.liujiaming.core.feign.hrm.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * 每月薪资记录
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-26
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_salary_month_record")
/** HrmSalaryMonthRecord对象 **/
public class HrmSalaryMonthRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "s_record_id", type = IdType.AUTO)
    private Integer sRecordId;

    /**
     * 报表标题
     **/
    private String title;

    /**
     * 年份
     **/
    private Integer year;

    /**
     * 月份
     **/
    private Integer month;

    /**
     * 计薪人数
     **/
    private Integer num;

    /**
     * 计薪开始时间
     **/
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date startTime;

    /**
     * 计薪结束日期
     **/
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date endTime;

    /**
     * 个人社保
     **/
    private BigDecimal personalInsuranceAmount;

    /**
     * 个人公积金
     **/
    private BigDecimal personalProvidentFundAmount;

    /**
     * 企业社保
     **/
    private BigDecimal corporateInsuranceAmount;

    /**
     * 企业公积金
     **/
    private BigDecimal corporateProvidentFundAmount;

    /**
     * 预计应发工资
     **/
    private BigDecimal expectedPaySalary;

    /**
     * 个人所得税
     **/
    private BigDecimal personalTax;

    /**
     * 预计实发工资
     **/
    private BigDecimal realPaySalary;

    /**
     * 薪资项表头
     **/
    private String optionHead;

    /**
     * 审批记录id
     **/
    private Integer examineRecordId;
    /**
     * 状态-1 薪资未生成 0 待审核 1 审核通过（归档） 2 审核拒绝  3 审核中  4 已撤回
     **/
    private Integer checkStatus;

    /**
     * 创建人Id
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;
}
