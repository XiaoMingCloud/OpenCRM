package com.liujiaming.core.feign.examine.entity;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
/** 新增审核记录返回VO **/
@NoArgsConstructor
public class ExamineRecordReturnVO implements Serializable {

    /**
     * 审核记录ID
     **/
    private Integer recordId;

    /**
     * 审核状态
     **/
    private Integer examineStatus;

    /**
     * 审核历史Id
     **/
    private List<Integer> examineLogIds;

    /**
     * 审核用户Id
     **/
    private List<Long> examineUserIds;


    public ExamineRecordReturnVO(Integer recordId, Integer examineStatus, List<Integer> examineLogIds) {
        this.recordId = recordId;
        this.examineStatus = examineStatus;
        this.examineLogIds = examineLogIds;
    }
}
