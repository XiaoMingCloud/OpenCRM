package com.liujiaming.examine.entity.VO;

import lombok.Data;

import java.util.Date;

/**
 * @author liujiaming
 * @date 2024/12/19
 */
@Data
public class ExamineRecordLogVO {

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
     * 审核人
     **/
    private String examineUserName;

    /**
     * 审核角色ID
     **/
    private Integer examineRoleId;

    /**
     * 创建人ID
     **/
    private Long createUserId;

    private Date createTime;

    /**
     * 审核时间
     **/
    private Date examineTime;


}
