package com.liujiaming.hrm.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QueryEmpInsuranceMonthBO extends PageEntity {

    /**
     * 年
     **/
    private Integer year;

    /**
     * 月
     **/
    private Integer month;
}
