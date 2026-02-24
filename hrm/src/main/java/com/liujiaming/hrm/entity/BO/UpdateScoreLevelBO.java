package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class UpdateScoreLevelBO {

    /**
     * 员工绩效id
     **/
    private Integer employeeAppraisalId;

    /**
     * 评分
     **/
    private BigDecimal score;

    /**
     * 考核结果
     **/
    private Integer levelId;

    /**
     * 原因
     **/
    private String reason;
}
