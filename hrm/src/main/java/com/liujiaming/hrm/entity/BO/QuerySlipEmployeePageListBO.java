package com.liujiaming.hrm.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuerySlipEmployeePageListBO extends PageEntity {

    /**
     * 员工名称
     **/
    private String employeeName;

    /**
     * 部门名称
     **/
    private Integer deptId;

    /**
     * 发送状态 0 未发送 1 已发送
     **/
    private Integer sendStatus;

}
