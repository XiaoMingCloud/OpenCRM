package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 合同表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-27
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_contract")
/** CrmContract对象 **/
public class CrmContract implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "contract_id", type = IdType.AUTO)
    private Integer contractId;

    /**
     * 合同名称
     **/
    private String name;

    /**
     * 客户ID
     **/
    private Integer customerId;

    /**
     * 商机ID
     **/
    private Integer businessId;

    /**
     * 0待审核、1通过、2拒绝、3审核中 4:撤回 5 未提交 6 创建 7 已删除 8 作废
     **/
    private Integer checkStatus;

    /**
     * 审核记录ID
     **/
    private Integer examineRecordId;

    /**
     * 下单日期
     **/
    private Date orderDate;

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
     * 合同编号
     **/
    private String num;

    /**
     * 开始时间
     **/
    private Date startTime;

    /**
     * 结束时间
     **/
    private Date endTime;

    /**
     * 合同金额
     **/
    private BigDecimal money;

    /**
     * 整单折扣
     **/
    private BigDecimal discountRate;

    /**
     * 产品总金额
     **/
    private BigDecimal totalPrice;

    /**
     * 合同类型
     **/
    private String types;

    /**
     * 付款方式
     **/
    private String paymentType;

    /**
     * 批次 比如附件批次
     **/
    private String batchId;

    /**
     * 客户签约人（联系人id）
     **/
    private Integer contactsId;

    /**
     * 备注
     **/
    private String remark;

    /**
     * 公司签约人
     **/
    private String companyUserId;


    /**
     * 最后跟进时间
     **/
    private Date lastTime;


    /**
     * 收到的款项
     **/
    private BigDecimal receivedMoney;
    /**
     * 未收到的款项
     **/
    private BigDecimal unreceivedMoney;

    /**
     * 产品列表
     **/
    @TableField(exist = false)
    private List<CrmContractProduct> list;
}
