package com.liujiaming.hrm.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QueryEmployeeAppraisalBO extends PageEntity {

    /**
     * 员工id
     **/
    private Integer employeeId;
}
