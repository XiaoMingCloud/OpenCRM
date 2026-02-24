package com.liujiaming.crm.entity.BO;

import lombok.Data;

import java.util.List;

@Data
/** 放入公海BO **/
public class CrmCustomerPoolBO {

    /**
     * 客户ID列表
     **/
    private List<Integer> ids;

    /**
     * 公海ID
     **/
    private Integer poolId;

    /**
     * 用户ID
     **/
    private Long userId;
}
