package com.liujiaming.crm.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;


@Data
@EqualsAndHashCode(callSuper = true)
@ToString
/** 联系人查询 **/
public class CrmContactsPageBO extends PageEntity {

    /**
     * 客户ID
     **/
    private Integer customerId;

    /**
     * 商机ID
     **/
    private Integer businessId;

    /**
     * 搜索条件
     **/
    private String search;

    /**
     * 审核状态
     **/
    private Integer checkStatus;
}
