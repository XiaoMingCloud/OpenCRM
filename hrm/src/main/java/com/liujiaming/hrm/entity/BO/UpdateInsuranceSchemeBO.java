package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UpdateInsuranceSchemeBO {
    /**
     * 员工ids
     **/
    private List<Integer> employeeIds;

    /**
     * 参保方案id
     **/
    private Integer schemeId;
}
