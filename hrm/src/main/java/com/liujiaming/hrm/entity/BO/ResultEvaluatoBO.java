package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class ResultEvaluatoBO {

    /**
     * 员工端考核id
     **/
    private Integer employeeAppraisalId;

    /**
     * 评分
     **/
    private BigDecimal score;

    /**
     * 考核等级
     **/
    private Integer levelId;

    /**
     * 评语
     **/
    private String evaluate;

    /**
     * 状态 1 提交 2 驳回目标 3 驳回评定
     **/
    private Integer status;

    /**
     * 驳回原因
     **/
    private String rejectReason;

    /**
     * 考核项评分
     **/
    private List<ResultEvaluatoSegBO> resultEvaluatoSegBOList;

    @Getter
    @Setter
    public static class ResultEvaluatoSegBO {
        /**
         * 考核项id
         **/
        private Integer segId;

        /**
         * 评分
         **/
        private BigDecimal score;

        /**
         * 评语
         **/
        private String evaluate;
    }
}
