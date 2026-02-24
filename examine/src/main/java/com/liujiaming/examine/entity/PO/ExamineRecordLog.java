package com.liujiaming.examine.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 审核日志表
 * </p>
 *
 * @author liujiaming
 * @since 2024-12-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_examine_record_log")
/** ExamineRecordLog对象 **/
public class ExamineRecordLog implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "log_id", type = IdType.AUTO)
    private Integer logId;

    /**
     * 审批ID
     **/
    private Long examineId;

    /**
     * 审批流程ID
     **/
    private Integer flowId;

    /**
     * 审批记录ID
     **/
    private Integer recordId;

    /**
     * 1 依次审批 2 会签 3 或签
     **/
    private Integer type;

    /**
     * 备注
     **/
    private String remarks;

    /**
     * 排序
     **/
    private Integer sort;

    /**
     * 审核状态0待审核、1通过、2拒绝、3审核中 4:撤回 5 未提交 6 创建 7 已删除 8 作废
     **/
    private Integer examineStatus;

    /**
     * 审核人ID
     **/
    private Long examineUserId;

    /**
     * 审核角色ID
     **/
    private Integer examineRoleId;

    /**
     * 创建人ID
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 修改时间
     **/
    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;

    /**
     * 批次ID
     **/
    private String batchId;


}
