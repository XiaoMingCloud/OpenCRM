package com.liujiaming.hrm.entity.VO;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class QueryChangeOptionValueVO {

    /**
     * 转正后工资
     **/
    private List<ChangeSalaryOptionVO> proSalary;

    /**
     * 转正后工资
     **/
    private List<ChangeSalaryOptionVO> salary;
}
