package com.liujiaming.core.feign.crm.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 审批字段对象
 **/
@Data
public class ExamineField implements Serializable {

    /**
     * 字段ID
     **/
    private Integer fieldId;

    /**
     * 字段展示名称
     **/
    private String name;

    /**
     * 字段名称
     **/
    private String fieldName;

    /**
     * 字段类型
     **/
    private Integer type;

    /**
     * 字段来源类型 0 自定义字段 1 固定字段
     **/
    private Integer fieldType;

    /**
     * 设置列表
     **/
    private List<String> setting;

    public ExamineField(Integer fieldId, String name, String fieldName, Integer type, Integer fieldType) {
        this.fieldId = fieldId;
        this.name = name;
        this.fieldName = fieldName;
        this.type = type;
        this.fieldType = fieldType;
    }

    public ExamineField() {
    }
}
