package com.liujiaming.core.feign.crm.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * @author liujiaming
 * @date 2024/9/16
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
/** 客户分析对象 **/
public class CustomerStats implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     **/
    private Long id;

    /**
     * 客户数量
     **/
    private Long customerNum;

    /**
     * 成交状态 0 未成交 1 已成交
     **/
    private Integer dealStatus;

    /**
     * 负责人ID
     **/
    private Long ownerUserId;

    /**
     * 创建时间(年月日)
     **/
    private String createDate;

    /**
     * 成交时间(年月日)
     **/
    private String dealDate;

}
