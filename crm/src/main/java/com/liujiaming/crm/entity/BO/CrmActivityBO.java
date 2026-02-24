package com.liujiaming.crm.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
/** 活动记录BO **/
public class CrmActivityBO extends PageEntity {

    /**
     * crm类型
     **/
    private Integer crmType;

    /**
     * 活动类型
     **/
    private Integer activityType;

    /**
     * 活动类型ID
     **/
    private Integer activityTypeId;


    /**
     * 搜索关键字
     **/
    private String search;

    /**
     * 间隔日
     **/
    private Integer intervalDay;

    /**
     * 开始时间
     **/
    private String startDate;

    /**
     * 结束时间
     **/
    private String endDate;
}
