package com.liujiaming.hrm.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Data;

@Data
public class QueryAttendancePageBO extends PageEntity {

    /**
     * 日期
     **/
    private String date;

    /**
     * 部门id
     **/
    private Integer deptId;

    /**
     * 搜索
     **/
    private String search;
}
