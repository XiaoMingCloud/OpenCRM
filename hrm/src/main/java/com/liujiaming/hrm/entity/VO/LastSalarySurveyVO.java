package com.liujiaming.hrm.entity.VO;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

/**
 * 上月薪资概况
 */
@Getter
@Setter
public class LastSalarySurveyVO {

    /**
     * 上月薪资记录id
     **/
    private Integer sRecordId;

    /**
     * 计薪人员
     **/
    private Integer total;

    /**
     * 实发工资
     **/
    private BigDecimal totalSalary;

    /**
     * 部门占比
     **/
    private List<DeptProportion> deptProportionList;

    @Getter
    @Setter
    public static class DeptProportion {

        /**
         * 部门id
         **/
        private Integer deptId;

        /**
         * 部门名称
         **/
        private String deptName;

        /**
         * 占比
         **/
        private BigDecimal proportion;

        /**
         * 部门薪资
         **/
        private BigDecimal totalSalary;
    }
}
