package com.liujiaming.hrm.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QueryEmployeeByDeptIdBO extends PageEntity {

    /**
     * 部门名称
     **/
    private Integer deptId;

    /**
     * 搜索
     **/
    private String search;
}
