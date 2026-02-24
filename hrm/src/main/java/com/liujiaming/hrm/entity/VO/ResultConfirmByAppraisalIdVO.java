package com.liujiaming.hrm.entity.VO;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class ResultConfirmByAppraisalIdVO {

    /**
     * 绩效id
     **/
    private Integer appraisalId;

    /**
     * 绩效名称
     **/
    private String appraisalName;

    /**
     * 总数
     **/
    private Integer totalNum;

    /**
     * 待确认数
     **/
    private Integer waitingNum;

    /**
     * 考评总分数
     **/
    private BigDecimal fullScore;

    /**
     * 是否开启强制分布 1 是 0 否
     **/
    private Integer isForce;

    /**
     * 是否在范围内 0 否 1 是
     **/
    private Integer hasInRange;

    /**
     * 等级段详情
     **/
    private List<LevelDetailInfosBean> levelDetailInfos;

    @Getter
    @Setter
    public static class LevelDetailInfosBean {

        /**
         * 等级id
         **/
        private Integer levelId;

        /**
         * 等级名称
         **/
        private String levelName;

        /**
         * 最小分数
         **/
        private BigDecimal minScore;

        /**
         * 最大分数
         **/
        private BigDecimal maxScore;

        /**
         * 最小人数比例
         **/
        private Integer minNum;

        /**
         * 最大人数比例
         **/
        private Integer maxNum;

        /**
         * 现状
         **/
        private BigDecimal actualWeight;

        /**
         * 人数
         **/
        private Integer actualNum;

        /**
         * 员工
         **/
        private List<EmployeesBean> employees;


    }

    @Getter
    @Setter
    public static class EmployeesBean {

        /**
         * 员工id
         **/
        private Integer employeeId;

        /**
         * 员工姓名
         **/
        private String employeeName;

        /**
         * 手机
         **/
        private String mobile;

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
         * 员工部门名称
         **/
        private String deptName;

        /**
         * 员工岗位
         **/
        private String post;


    }
}
