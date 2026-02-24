package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 考核目标确认人
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_achievement_appraisal_target_confirmors")
/** HrmAchievementAppraisalTargetConfirmors对象 **/
public class HrmAchievementAppraisalTargetConfirmors implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "target_confirmors_id", type = IdType.AUTO)
    private Integer targetConfirmorsId;

    /**
     * 考核id
     **/
    private Integer appraisalId;

    /**
     * 1 员工本人 2 直属上级 3 所在部门负责人 4 上级部门负责人 5 指定目标确认人
     **/
    private Integer type;

    /**
     * 指定确认人id
     **/
    private Integer employeeId;

    /**
     * 步骤号 从小到大
     **/
    private Integer sort;


    @TableField(exist = false)
    private String employeeName;

    @TableField(exist = false)
    private Integer status;


}
