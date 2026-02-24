package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 联系人表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-26
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_contacts")
/** CrmContacts对象 **/
public class CrmContacts implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "contacts_id", type = IdType.AUTO)
    private Integer contactsId;

    /**
     * 联系人名称
     **/
    private String name;

    /**
     * 下次联系时间
     **/
    private Date nextTime;

    /**
     * 手机
     **/
    private String mobile;

    /**
     * 电话
     **/
    private String telephone;

    /**
     * 电子邮箱
     **/
    private String email;

    /**
     * 职务
     **/
    private String post;

    /**
     * 客户ID
     **/
    private Integer customerId;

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
     * 批次
     **/
    private String batchId;


    /**
     * 最后跟进时间
     **/
    private Date lastTime;

    @TableField(exist = false)
    private String policymakers;


}
