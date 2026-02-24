package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 线索表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-21
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_leads")
/** CrmLeads对象 **/
public class CrmLeads implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "leads_id", type = IdType.AUTO)
    private Integer leadsId;

    /**
     * 1已转化 0 未转化
     **/
    private Integer isTransform;

    /**
     * 跟进状态 0未跟进1已跟进
     **/
    private Integer followup;

    /**
     * 线索名称
     **/
    private String leadsName;

    /**
     * 客户id
     **/
    private Integer customerId;

    /**
     * 下次联系时间
     **/
    private Date nextTime;

    /**
     * 电话
     **/
    private String telephone;

    /**
     * 手机号
     **/
    private String mobile;

    /**
     * 邮箱
     **/
    private String email;

    /**
     * 地址
     **/
    private String address;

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
     * 1 分配
     **/
    private Integer isReceive;

    /**
     * 最后跟进时间
     **/
    private Date lastTime;

    /**
     * 最后一条跟进记录
     **/
    private String lastContent;


}
