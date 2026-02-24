package com.liujiaming.examine.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 审批条件表
 * </p>
 *
 * @author liujiaming
 * @since 2024-11-18
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_examine_condition")
/** ExamineCondition对象 **/
public class ExamineCondition implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "condition_id", type = IdType.AUTO)
    private Integer conditionId;

    /**
     * 条件名称
     **/
    private String conditionName;

    /**
     * 审批流程ID
     **/
    private Integer flowId;

    /**
     * 优先级 数字越低优先级越高
     **/
    private Integer priority;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 创建人ID
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 批次ID
     **/
    private String batchId;


}
