package com.liujiaming.hrm.entity.VO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeArchivesFieldVO {

    /**
     * 主键ID
     **/
    private Integer fieldId;

    /**
     * 字段名称
     **/
    private String name;

    /**
     * 标签分组 * 1 员工个人信息 2 通讯信息
     **/
    private Integer labelGroup;

    /**
     * 是否员工可见 0 否 1 是
     **/
    private Integer isEmployeeVisible;

    /**
     * 是否员工可修改 0 否 1 是
     **/
    private Integer isEmployeeUpdate;
}
