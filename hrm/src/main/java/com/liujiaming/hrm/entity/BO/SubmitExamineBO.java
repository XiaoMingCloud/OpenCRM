package com.liujiaming.hrm.entity.BO;

import com.liujiaming.core.feign.examine.entity.ExamineRecordSaveBO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SubmitExamineBO {

    /**
     * 薪资记录id
     **/
    private Integer sRecordId;

    /**
     * 审核人id
     **/
    private Long checkUserId;

    private Integer examineRecordId;

    private Integer checkStatus;

    /**
     * 审批数据
     **/
    private ExamineRecordSaveBO examineFlowData;
}
