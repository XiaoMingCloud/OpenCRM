package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 客户表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-29
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_customer")
/** CrmCustomer对象 **/
public class CrmCustomer implements Serializable {

    private static final long serialVersionUID = 1L;


    /**
     * 客户id
     **/
    @TableId(value = "customer_id", type = IdType.AUTO)
    private Integer customerId;

    /**
     * 客户名称
     **/
    private String customerName;

    /**
     * 跟进状态 0未跟进1已跟进
     **/
    private Integer followup;

    /**
     * 1锁定
     **/
    private Integer isLock;

    /**
     * 下次联系时间
     **/
    private Date nextTime;

    /**
     * 成交状态 0 未成交 1 已成交
     **/
    private Integer dealStatus;

    /**
     * 成交时间
     **/
    private Date dealTime;

    /**
     * 首要联系人ID
     **/
    private Integer contactsId;

    /**
     * 手机
     **/
    private String mobile;

    /**
     * 电话
     **/
    private String telephone;

    /**
     * 网址
     **/
    private String website;

    /**
     * 邮箱
     **/
    private String email;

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
     * 省市区
     **/
    private String address;

    /**
     * 定位信息
     **/
    private String location;

    /**
     * 详细地址
     **/
    private String detailAddress;

    /**
     * 地理位置经度
     **/
    private String lng;

    /**
     * 地理位置维度
     **/
    private String lat;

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
     * 客户状态 1 正常 2锁定 3删除
     **/
    private Integer status;

    /**
     * 最后跟进时间
     **/
    private Date lastTime;

    /**
     * 放入公海时间
     **/
    private Date poolTime;

    /**
     * 1 分配 2 领取
     **/
    private Integer isReceive;

    /**
     * 最后一条跟进记录
     **/
    private String lastContent;

    /**
     * 接收到客户时间
     **/
    private Date receiveTime;

    /**
     * 进入公海前负责人id
     **/
    private Long preOwnerUserId;


}
