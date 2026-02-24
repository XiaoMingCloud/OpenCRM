package com.liujiaming.hrm.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QueryInsurancePageListBO extends PageEntity {

    /**
     * 每月社保记录id
     **/
    private Integer iRecordId;

    /**
     * 员工名称
     **/
    private String employeeName;

    /**
     * 参保方案id
     **/
    private Integer schemeId;

    /**
     * 参保城市
     **/
    private String city;

    /**
     * 0 停保 1 参保
     **/
    private Integer status;
}
