package com.liujiaming.crm.entity.BO;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Data
/** 回款计划BO **/
public class CrmReceivablesPlanBO {

    /**
     * 合同ID
     **/
    private Integer contractId;

    /**
     * 客户ID
     **/
    private Integer customerId;

    /**
     * 回款计划ID
     **/
    private Integer receivablesId;

    /**
     * 计划回款金额
     **/
    private BigDecimal money;

    /**
     * 计划回款日期
     **/
    private String returnDate;

    /**
     * 计划回款方式
     **/
    private String returnType;

    /**
     * 提前几天提醒
     **/
    private Integer remind;

    /**
     * 提醒日期
     **/
    private String remindDate;

    /**
     * 备注
     **/
    private String remark;
}
