package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * 员工绩效结果评定表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_achievement_employee_evaluato")
/** HrmAchievementEmployeeEvaluato对象 **/
public class HrmAchievementEmployeeEvaluato implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "employee_evaluato_id", type = IdType.AUTO)
    private Integer employeeEvaluatoId;

    /**
     * 员工端考核id
     **/
    private Integer employeeAppraisalId;

    /**
     * 绩效id
     **/
    private Integer appraisalId;

    /**
     * 确认人
     **/
    private Integer employeeId;

    /**
     * 权重
     **/
    private BigDecimal weight;

    /**
     * 评分
     **/
    private BigDecimal score;

    /**
     * 考核等级
     **/
    private Integer levelId;

    /**
     * 评语
     **/
    private String evaluate;

    /**
     * 驳回原因
     **/
    private String rejectReason;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;

    private Integer sort;

    /**
     * 0 待评定 1 已评定 2 驳回目标 3 驳回评定
     **/
    private Integer status;


}
