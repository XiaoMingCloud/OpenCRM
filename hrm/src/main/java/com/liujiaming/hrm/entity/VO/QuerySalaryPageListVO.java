package com.liujiaming.hrm.entity.VO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class QuerySalaryPageListVO {

    /**
     * 员工薪资记录id
     **/
    private Integer sEmpRecordId;

    /**
     * 员工id
     **/
    private Integer employeeId;

    /**
     * 工号
     **/
    private String jobNumber;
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
     * 实际计薪时长
     **/
    private BigDecimal actualWorkDay;

    /**
     * 月计薪时长
     **/
    private BigDecimal needWorkDay;

    /**
     * 薪资项值
     **/
    private List<SalaryValue> salary;

    private Integer isDel;

    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    public static class SalaryValue {
        /**
         * 薪资项id
         **/
        private Integer id;
        /**
         * 薪资项code
         **/
        private Integer code;
        /**
         * 值
         **/
        private String value;
        /**
         * 是否固定
         **/
        private Integer isFixed;
        /**
         * 薪资项名称
         **/
        private String name;
    }
}
