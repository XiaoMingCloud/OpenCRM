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
 * 员工绩效考核项评定表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_achievement_employee_evaluato_seg")
/** HrmAchievementEmployeeEvaluatoSeg对象 **/
public class HrmAchievementEmployeeEvaluatoSeg implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "employee_evaluato_seg_id", type = IdType.AUTO)
    private Integer employeeEvaluatoSegId;

    /**
     * 员工端考核id
     **/
    private Integer employeeAppraisalId;

    /**
     * 评定id
     **/
    private Integer employeeEvaluatoId;

    /**
     * 考核项id
     **/
    private Integer segId;

    /**
     * 评定人id
     **/
    private Integer employeeId;

    /**
     * 评分
     **/
    private BigDecimal score;

    /**
     * 评语
     **/
    private String evaluate;

    private Integer status;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;

    /**
     * 评定人
     **/
    @TableField(exist = false)
    private String employeeName;


}
