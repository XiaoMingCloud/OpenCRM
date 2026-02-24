package com.liujiaming.examine.entity.VO;

import lombok.Data;

import java.util.List;

@Data
/** 审批条件查询VO **/
public class ExamineFlowConditionVO {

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
    private List<ExamineFlowVO> examineDataList;

    /**
     * 审批字段信息，可以为空数组
     **/
    private List<ExamineFlowConditionDataVO> conditionDataList;
}
