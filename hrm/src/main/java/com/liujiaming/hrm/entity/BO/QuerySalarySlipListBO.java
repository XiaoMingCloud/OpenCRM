package com.liujiaming.hrm.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuerySalarySlipListBO extends PageEntity {
    /**
     * 开始时间 yyyy-mm
     */
    private String startTime;

    /**
     * 结束时间 yyyy-mm
     */
    private String endTime;

    /**
     * 排序类型 1 发放时间 2 实发工资
     **/
    private Integer orderType;

    /**
     * 1 倒序 2 正序
     **/
    private Integer order;


}
