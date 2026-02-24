package com.liujiaming.core.feign.examine.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * 审核日志表
 * </p>
 *
 * @author liujiaming
 * @since 2024-12-04
 */
@Data
public class ExamineRecordLog implements Serializable {

    private static final long serialVersionUID = 1L;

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
     * 备注
     **/
    private String remarks;

    /**
     * 审批记录ID
     **/
    private Integer recordId;

    /**
     * 1 依次审批 2 会签 3 或签
     **/
    private Integer type;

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
    private Long createUserId;

    /**
     * 批次ID
     **/
    private String batchId;


}
