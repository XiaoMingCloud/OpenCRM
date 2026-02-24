package com.liujiaming.hrm.entity.VO;

import com.liujiaming.hrm.entity.PO.HrmAchievementEmployeeSeg;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class EmployeeAppraisalDetailVO {

    /**
     * 员工id
     **/
    private Integer employeeId;

    /**
     * 考核人
     **/
    private String employeeName;

    /**
     * 手机号
     **/
    private String mobile;

    /**
     * 评分
     **/
    private BigDecimal score;

    /**
     * 考核结果id
     **/
    private Integer levelId;

    /**
     * 考核结果
     **/
    private String levelName;

    /**
     * 满分
     **/
    private BigDecimal fullScore;

    /**
     * 考核状态 1 待填写 2 待目标确认 3 待评定 4 待结果确认 5 终止绩效
     **/
    private Integer status;

    /**
     * 绩效状态 0 未开启考核 1 绩效填写中 2 绩效评定中 3 结果确认中 4 归档
     **/
    private Integer appraisalStatus;

    /**
     * 是否可以填写 0 否 1 是
     **/
    private Integer isWrite;

    /**
     * 目标确认人
     **/
    private List<SimpleHrmEmployeeVO> confirmorsList;

    /**
     * 结果评定人
     **/
    private List<EvaluatorsVO> evaluatorsList;

    /**
     * 结果确认人
     **/
    private List<SimpleHrmEmployeeVO> resultConfirmors;

    /**
     * 固定考核项
     **/
    private List<HrmAchievementEmployeeSeg> fixedSegList;

    /**
     * 非固定考核项
     **/
    private List<HrmAchievementEmployeeSeg> noFixedSegList;

    /**
     * 考评结果
     **/
    private List<EvaluatoResultVO> evaluatoResultList;

    /**
     * 考核模板
     **/
    private AchievementTableTempVO tableTemp;


    @Getter
    @Setter
    public static class EvaluatorsVO extends SimpleHrmEmployeeVO {

        /**
         * 权重
         **/
        private BigDecimal weight;
    }


}
