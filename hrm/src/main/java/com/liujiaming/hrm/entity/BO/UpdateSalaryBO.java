package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
public class UpdateSalaryBO {

    /**
     * 员工薪资记录id
     **/
    private Integer sEmpRecordId;

    /**
     * 薪资项
     **/
    private Map<Integer, String> salaryValues;

}
