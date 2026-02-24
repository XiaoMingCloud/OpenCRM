package com.liujiaming.hrm.entity.VO;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
public class QueryMyAppraisalVO {

    /**
     * 员工绩效id
     **/
    private Integer employeeAppraisalId;

    /**
     * 绩效id
     **/
    private Integer appraisalId;

    /**
     * 绩效名称
     **/
    private String appraisalName;

    /**
     * 开始时间
     **/
    private Date startTime;

    /**
     * 结束时间
     **/
    private Date endTime;

    /**
     * 考核时间
     **/
    private String appraisalTime;

    /**
     * 跟进人
     **/
    private String followUpEmployeeName;

    /**
     * 分数
     **/
    private BigDecimal score;

    /**
     * 考核状态
     **/
    private Integer status;

    /**
     * 考评结果
     **/
    private String levelName;
    /**
     * 是否展示草稿 0 否 1 是
     **/
    private Integer isDraft;


}
