package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class UpdateInsuranceProjectBO {

    /**
     * 员工每月社保记录id
     **/
    private Integer iEmpRecordId;

    /**
     * 员工每月社保记录id数组(批量操作)
     **/
    private List<Integer> iEmpRecordIds;

    /**
     * 参保方案id
     **/
    private Integer schemeId;

    /**
     * 修改后的参保项目
     **/
    private List<Project> projectList;

    @Getter
    @Setter
    public static class Project {
        /**
         * 项目id
         **/
        private Integer projectId;

        /**
         * 默认基数
         **/
        private BigDecimal defaultAmount;

        /**
         * 公司缴纳金额
         **/
        private BigDecimal corporateAmount;

        /**
         * 个人缴纳金额
         **/
        private BigDecimal personalAmount;

    }
}
