package com.liujiaming.hrm.entity.VO;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ChangeSalaryRecordVO {
    /**
     * 转正后工资
     **/
    private List<ChangeSalaryOptionVO> oldSalary;

    /**
     * 转正后工资
     **/
    private List<ChangeSalaryOptionVO> newSalary;
}
