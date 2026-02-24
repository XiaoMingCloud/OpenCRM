package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SetInterviewResultBO {
    /**
     * 面试id
     **/
    private Integer interviewId;

    /**
     * 候选人id
     **/
    private Integer candidateId;

    /**
     * 备注
     **/
    private String remark;

    /**
     * 面试情况 1面试未完成 2面试通过 3面试未通过 4 面试取消
     **/
    private Integer result;

    /**
     * 评价
     **/
    private String evaluate;

    /**
     * 取消原因
     **/
    private String cancelReason;
}
