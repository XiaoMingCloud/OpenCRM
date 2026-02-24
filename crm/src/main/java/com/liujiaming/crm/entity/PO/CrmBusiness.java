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
 * 商机表
 * </p>
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_business")
/** CrmBusiness对象 **/
public class CrmBusiness implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "business_id", type = IdType.AUTO)
    private Integer businessId;

    /**
     * 商机状态组
     **/
    private Integer typeId;

    /**
     * 销售阶段
     **/
    private Integer statusId;

    /**
     * 下次联系时间
     **/
    private Date nextTime;

    /**
     * 客户ID
     **/
    private Integer customerId;

    /**
     * 首要联系人ID
     **/
    private Integer contactsId;

    /**
     * 预计成交日期
     **/
    private Date dealDate;

    /**
     * 跟进状态 0未跟进1已跟进
     **/
    private Integer followup;

    /**
     * 商机名称
     **/
    private String businessName;

    /**
     * 商机金额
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
     * 批次 比如附件批次
     **/
    private String batchId;

    /**
     * 1赢单2输单3无效
     **/
    private Integer isEnd;

    private String statusRemark;

    /**
     * 1正常 3  删除
     **/
    private Integer status;

    /**
     * 最后跟进时间
     **/
    private Date lastTime;


}
