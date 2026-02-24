package com.liujiaming.hrm.entity.VO;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class QuerySalaryListVO {

    private Integer sEmpRecordId;

    /**
     * 年
     **/
    private Integer year;

    /**
     * 月
     **/
    private Integer month;

    /**
     * 开始日期
     **/
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date startTime;

    /**
     * 结束日期
     **/
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date endTime;

    /**
     * 应发工资
     **/
    private String shouldSalary;

    /**
     * 个人所得税
     **/
    private String personalTax;

    /**
     * 实发工资
     **/
    private String realSalary;

}
