package com.liujiaming.hrm.entity.VO;

import com.liujiaming.hrm.entity.PO.HrmEmployeeSalaryCard;
import com.liujiaming.hrm.entity.PO.HrmEmployeeSocialSecurityInfo;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SalarySocialSecurityVO {

    /**
     * 工资卡信息
     **/
    private HrmEmployeeSalaryCard salaryCard;

    /**
     * 社保信息
     **/
    private HrmEmployeeSocialSecurityInfo socialSecurityInfo;
}
