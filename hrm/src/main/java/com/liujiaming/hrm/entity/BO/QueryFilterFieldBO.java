package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
/** 高级筛选字段 **/
public class QueryFilterFieldBO {

    /**
     * 字段类型
     **/
    private Integer type;
    /**
     * 条件
     **/
    private Integer conditionType;
    /**
     * 值
     **/
    private List<String> value;
    /**
     * 字段名称
     **/
    private String name;
    /**
     * 开始时间
     **/
    private String start;
    /**
     * 结束时间
     **/
    private String end;
}
