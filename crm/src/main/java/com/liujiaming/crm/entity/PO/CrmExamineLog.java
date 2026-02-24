package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 审核日志表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-28
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_examine_log")
/** CrmExamineLog对象 **/
public class CrmExamineLog implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     **/
    @TableId(value = "log_id", type = IdType.AUTO)
    private Long logId;

    /**
     * 审批记录ID
     **/
    private Integer recordId;

    /**
     * 审核步骤ID
     **/
    private Long examineStepId;

    /**
     * 审核状态 0 未审核 1 审核通过 2 审核拒绝3 撤回审核
     **/
    private Integer examineStatus;

    /**
     * 创建人
     **/
    private Long createUser;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 审核人
     **/
    private Long examineUser;

    /**
     * 审核时间
     **/
    private Date examineTime;

    /**
     * 审核备注
     **/
    private String remarks;

    /**
     * 是否是撤回之前的日志 0或者null为新数据 1：撤回之前的数据
     **/
    private Integer isRecheck;

    private Integer orderId;


}
