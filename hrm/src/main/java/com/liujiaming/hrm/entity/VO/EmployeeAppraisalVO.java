package com.liujiaming.hrm.entity.VO;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
/** 员工绩效详情对象 **/
public class EmployeeAppraisalVO {

    /**
     * 员工id
     **/
    private Integer employeeId;

    /**
     * 员工绩效id
     **/
    private String employeeAppraisalId;

    /**
     * 分数
     **/
    private BigDecimal score;
//    private String score;

    /**
     * 考核状态 1 待填写 2 待目标确认 3 待评定 4 待结果确认 5 终止绩效 6 考核完成
     **/
    private Integer status;

    /**
     * 考核名称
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
     * 等级
     **/
    private String resultLevel;

    /**
     * 考评时间
     **/
    private String appraisalTime;

}
