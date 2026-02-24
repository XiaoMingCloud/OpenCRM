package com.liujiaming.hrm.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotNull;

@Getter
@Setter
public class QueryEmployeeListByAppraisalIdBO extends PageEntity {

    /**
     * 考核id
     **/
    @NotNull
    private Integer appraisalId;

    /**
     * 员工名称
     **/
    private String employeeName;

    /**
     * 部门id
     **/
    private Integer deptId;

    /**
     * 等级id
     **/
    private Integer levelId;

    /**
     * 考核状态 1 待填写 2 待目标确认 3 待结果评定 4 待结果确认
     **/
    private Integer status;

}
