package com.liujiaming.hrm.entity.VO;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Setter
@Getter
public class QueryInsurancePageListVO {
    /**
     * 员工社保记录id
     **/
    private Integer iEmpRecordId;

    /**
     * 员工id
     **/
    private Integer employeeId;

    /**
     * 员工姓名
     **/
    private String employeeName;

    /**
     * 部门
     **/
    private String deptName;

    /**
     * 职位
     **/
    private String post;

    /**
     * 工号
     **/
    private String jobNumber;

    /**
     * 入职时间
     **/
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date entryTime;

    /**
     * 手机号码
     **/
    private String mobile;

    /**
     * 参保城市
     **/
    private String city;

    /**
     * 社保方案id
     **/
    private Integer schemeId;

    /**
     * 社保方案
     **/
    private String schemeName;

    /**
     * 个人社保金额
     **/
    private BigDecimal personalInsuranceAmount;

    /**
     * 个人公积金金额
     **/
    private BigDecimal personalProvidentFundAmount;

    /**
     * 公司社保金额
     **/
    private BigDecimal corporateInsuranceAmount;

    /**
     * 公司社保金额
     **/
    private BigDecimal corporateProvidentFundAmount;

    private Integer isDel;
}
