package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * 回款计划表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-28
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_receivables_plan")
/** CrmReceivablesPlan对象 **/
public class CrmReceivablesPlan implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "receivables_plan_id", type = IdType.AUTO)
    private Integer receivablesPlanId;

    /**
     * 期数
     **/
    private String num;

    /**
     * 回款ID
     **/
    private Integer receivablesId;

    /**
     * 1完成 0 未完成
     **/
    private Integer status;

    /**
     * 计划回款金额
     **/
    private BigDecimal money;

    /**
     * 计划回款日期
     **/
    private Date returnDate;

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
    private Date remindDate;

    /**
     * 备注
     **/
    private String remark;

    /**
     * 创建人ID
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 负责人ID
     **/
    private Long ownerUserId;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 更新时间
     **/
    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;

    /**
     * 附件批次ID
     **/
    private String batchId;

    /**
     * 实际回款金额
     **/
    private BigDecimal realReceivedMoney;

    /**
     * 实际回款日期
     **/
    private Date realReturnDate;

    /**
     * 未回款金额
     **/
    private BigDecimal unreceivedMoney;

    /**
     * 回款状态 0 待回款 1 回款完成 2 部分回款 3 作废 4 逾期 5 待生效
     **/
    private Integer receivedStatus;

    /**
     * 合同ID
     **/
    private Integer contractId;

    /**
     * 客户ID
     **/
    private Integer customerId;


    /**
     * 客户名称
     **/
    @TableField(exist = false)
    private String customerName;

    /**
     * 合同期数
     **/
    @TableField(exist = false)
    private String contractNum;


}
