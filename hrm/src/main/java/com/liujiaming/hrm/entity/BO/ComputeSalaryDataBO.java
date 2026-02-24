package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ComputeSalaryDataBO {

    /**
     * 是否同步社保数据
     **/
    private Boolean isSyncInsuranceData;

    /**
     * 薪资记录id
     **/
    private Integer sRecordId;
}
