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
 * 回款表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-28
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_receivables")
/** CrmReceivables对象 **/
public class CrmReceivables implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 回款ID
     **/
    @TableId(value = "receivables_id", type = IdType.AUTO)
    private Integer receivablesId;

    /**
     * 回款编号
     **/
    private String number;

    /**
     * 回款计划ID
     **/
    private Integer receivablesPlanId;

    /**
     * 客户ID
     **/
    private Integer customerId;

    /**
     * 合同ID
     **/
    private Integer contractId;

    /**
     * 0待审核、1通过、2拒绝、3审核中 4:撤回 5 未提交
     **/
    private Integer checkStatus;

    /**
     * 审核记录ID
     **/
    private Integer examineRecordId;

    /**
     * 回款日期
     **/
    private Date returnTime;

    /**
     * 回款方式
     **/
    private String returnType;

    /**
     * 回款金额
     **/
    private BigDecimal money;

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
     * 备注
     **/
    private String remarks;

    /**
     * 批次
     **/
    private String batchId;


}
