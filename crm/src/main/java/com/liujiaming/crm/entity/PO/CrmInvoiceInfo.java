package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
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
@TableName("xiaomingcloud_crm_invoice_info")
/** CrmInvoiceInfo对象 **/
public class CrmInvoiceInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 发票信息id
     **/
    @TableId(value = "info_id", type = IdType.AUTO)
    private Integer infoId;

    /**
     * 客户id
     **/
    private Integer customerId;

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
     * 备注
     **/
    private String remark;

    /**
     * 创建人id
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;


}
