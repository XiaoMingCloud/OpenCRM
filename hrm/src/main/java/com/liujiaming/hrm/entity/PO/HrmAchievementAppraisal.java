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
 * 绩效考核
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_achievement_appraisal")
/** HrmAchievementAppraisal对象 **/
public class HrmAchievementAppraisal implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "appraisal_id", type = IdType.AUTO)
    private Integer appraisalId;

    /**
     * 考核名称
     **/
    private String appraisalName;

    /**
     * 1 月 2 季 3 年 4 半年
     **/
    private Integer cycleType;

    /**
     * 考核开始时间
     **/
    private Date startTime;

    /**
     * 考核结束时间
     **/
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
    private String resultConfirmors;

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
    private String employeeIds;

    /**
     * 考核部门
     **/
    private String deptIds;
    /**
     * 考核步骤进度 -1 未开启 0 发起考核 1 确定目标 2 评定结果 3 确定结果
     **/
    private Integer appraisalSteps;
    /**
     * 进行中步骤进度 -1 未开启 0 发起考核 1 确定目标 2 评定结果 3 确定结果
     **/
    private Integer activateSteps;
    /**
     * 绩效状态 0 未开启考核 1 绩效填写中 2 绩效评定中 3 结果确认中 4 归档
     **/
    private Integer status;

    /**
     * 是否终止 0 否 1 是
     **/
    private Integer isStop;

    /**
     * 终止时间
     **/
    private Date stopTime;


    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;


}
