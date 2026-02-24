package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 *
 * </p>
 *
 * @author liujiaming
 * @since 2024-07-06
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_invoice")
/** CrmInvoice对象 **/
public class CrmInvoice implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 发票id
     **/
    @TableId(value = "invoice_id", type = IdType.AUTO)
    private Integer invoiceId;

    /**
     * 发票申请编号
     **/
    private String invoiceApplyNumber;

    /**
     * 客户id
     **/
    private Integer customerId;

    /**
     * 客户名称
     **/
    @TableField(exist = false)
    private String customerName;

    /**
     * 合同id
     **/
    private Integer contractId;

    /**
     * 合同编号
     **/
    @TableField(exist = false)
    private String contractNum;

    /**
     * 合同金额
     **/
    @TableField(exist = false)
    private String contractMoney;

    /**
     * 开票金额
     **/
    private BigDecimal invoiceMoney;

    /**
     * 开票日期
     **/
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date invoiceDate;

    /**
     * 开票类型
     **/
    private Integer invoiceType;

    /**
     * 备注
     **/
    private String remark;

    /**
     * 抬头类型 1单位 2个人
     **/
    private Integer titleType;

    /**
     * 开票抬头
     **/
    private String invoiceTitle;

    /**
     * 纳税识别号
     **/
    private String taxNumber;

    /**
     * 开户行
     **/
    private String depositBank;

    /**
     * 开户账户
     **/
    private String depositAccount;

    /**
     * 开票地址
     **/
    private String depositAddress;

    /**
     * 电话
     **/
    private String telephone;

    /**
     * 联系人名称
     **/
    private String contactsName;

    /**
     * 联系方式
     **/
    private String contactsMobile;

    /**
     * 邮寄地址
     **/
    private String contactsAddress;

    /**
     * 审批记录id
     **/
    private Integer examineRecordId;

    /**
     * 审核状态 0待审核、1通过、2拒绝、3审核中、4撤回
     **/
    private Integer checkStatus;

    /**
     * 负责人id
     **/
    private Long ownerUserId;

    /**
     * 负责人名称
     **/
    @TableField(exist = false)
    private String ownerUserName;

    /**
     * 创建人名称
     **/
    @TableField(exist = false)
    private String createUserName;

    /**
     * 发票号码
     **/
    private String invoiceNumber;

    /**
     * 实际开票日期
     **/
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    private Date realInvoiceDate;

    /**
     * 物流单号
     **/
    private String logisticsNumber;

    /**
     * 开票状态
     **/
    private Integer invoiceStatus;

    /**
     * 创建人id
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    @TableField(exist = false)
    /** 审核人ID **/
    private Long checkUserId;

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
     * 批次id
     **/
    private String batchId;


}
