package com.liujiaming.hrm.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QueryEmployeeListBO extends PageEntity {
    /**
     * 搜索
     **/
    private String search;

    /**
     * 部门id
     **/
    private Integer deptId;

}
