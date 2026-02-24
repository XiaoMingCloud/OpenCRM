package com.liujiaming.hrm.entity.VO;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.liujiaming.hrm.entity.PO.HrmAchievementAppraisalEvaluators;
import com.liujiaming.hrm.entity.PO.HrmAchievementAppraisalScoreLevel;
import com.liujiaming.hrm.entity.PO.HrmAchievementAppraisalTargetConfirmors;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.List;

@Getter
@Setter
public class AppraisalInformationBO {

    /**
     * 考核Id
     **/
    private Integer appraisalId;

    /**
     * 考核名称
     **/
    @NotBlank(message = "考核名称不能为空")
    private String appraisalName;

    /**
     * 1 月 2 季 3 年 4 半年
     **/
    private Integer cycleType;

    /**
     * 考核开始时间
     **/
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date startTime;

    /**
     * 考核结束时间
     **/
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date endTime;

    /**
     * 考核表模板id
     **/
    private Integer tableId;

    /**
     * 考核目标填写人 1 本人
     **/
    private Integer writtenBy;

    /**
     * 考核结果确认人
     **/
    private List<SimpleHrmEmployeeVO> resultConfirmors;

    /**
     * 考评总分数
     **/
    private BigDecimal fullScore;

    /**
     * 是否开启强制分布 1 是 0 否
     **/
    private Integer isForce;

    /**
     * 考核员工
     **/
    private List<SimpleHrmEmployeeVO> employeeIds;

    /**
     * 考核部门
     **/
    private Collection<Integer> deptIds;

    /**
     * 目标确认人
     **/
    private List<HrmAchievementAppraisalTargetConfirmors> targetConfirmorsList;

    /**
     * 结果确认人
     **/
    private List<HrmAchievementAppraisalEvaluators> evaluatorsList;

    /**
     * 分值等级
     **/
    private List<HrmAchievementAppraisalScoreLevel> scoreLevelList;

    /**
     * 绩效状态 0 未开启考核 1 绩效填写中 2 绩效评定中 3 结果确认中 4 归档
     **/
    private Integer status;

    /**
     * 是否终止 0 否 1 是
     **/
    private Integer isStop;
}
