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
@TableName("xiaomingcloud_crm_return_visit")
/** CrmReturnVisit对象 **/
public class CrmReturnVisit implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 回访id
     **/
    @TableId(value = "visit_id", type = IdType.AUTO)
    private Integer visitId;

    /**
     * 回访编号
     **/
    private String visitNumber;

    /**
     * 回访时间
     **/
    private Date visitTime;

    /**
     * 回访人id
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long ownerUserId;

    /**
     * 客户id
     **/
    private Integer customerId;

    /**
     * 合同id
     **/
    private Integer contractId;

    /**
     * 联系人id
     **/
    private Integer contactsId;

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
