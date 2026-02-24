package com.liujiaming.hrm.entity.BO;

import com.liujiaming.hrm.entity.VO.ChangeSalaryOptionVO;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SetFixSalaryRecordBO {

    /**
     * 员工id
     **/
    private Integer employeeId;

    /**
     * 试用期工资
     **/
    private List<ChangeSalaryOptionVO> proSalary;

    /**
     * 试用期总计
     **/
    private String proSum;

    /**
     * 转正后工资
     **/
    private List<ChangeSalaryOptionVO> salary;

    /**
     * 转正后总计
     **/
    private String sum;

    /**
     * 备注
     **/
    private String remarks;

    /**
     * 定薪记录id
     **/
    private Integer id;
}
