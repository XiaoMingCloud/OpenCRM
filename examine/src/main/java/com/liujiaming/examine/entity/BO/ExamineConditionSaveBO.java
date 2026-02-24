package com.liujiaming.examine.entity.BO;

import lombok.Data;

import java.util.List;

@Data
/** 审批条件保存BO **/
public class ExamineConditionSaveBO {

    /**
     * 排序，从小到大
     **/
    private Integer sort;

    /**
     * 条件名称
     **/
    private String conditionName;

    /**
     * 审批流程
     **/
    private List<ExamineDataSaveBO> examineDataList;

    /**
     * 审批字段信息，可以为空数组
     **/
    private List<ExamineConditionDataSaveBO> conditionDataList;
}
