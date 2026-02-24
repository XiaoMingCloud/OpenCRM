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
 * 员工绩效考核
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_achievement_employee_appraisal")
/** HrmAchievementEmployeeAppraisal对象 **/
public class HrmAchievementEmployeeAppraisal implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "employee_appraisal_id", type = IdType.AUTO)
    private Integer employeeAppraisalId;

    /**
     * 员工id
     **/
    private Integer employeeId;

    /**
     * 绩效id
     **/
    private Integer appraisalId;

    /**
     * 考核状态 1 待填写 2 待目标确认 3 待评定 4 待结果确认 5 终止绩效
     **/
    private Integer status;

    /**
     * 评分
     **/
    private BigDecimal score;

    /**
     * 考核结果
     **/
    private Integer levelId;

    /**
     * 结果阅读状态 0 未读 1 已读
     **/
    private Integer readStatus;

    /**
     * 跟进员工id
     **/
    private Integer followUpEmployeeId;

    /**
     * 跟进员工排序
     **/
    private Integer followSort;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 是否为草稿 0否 1是
     **/
    private Integer isDraft;

}
