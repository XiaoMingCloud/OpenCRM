package com.liujiaming.examine.entity.VO;

import com.liujiaming.core.feign.crm.entity.SimpleCrmInfo;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * @author liujiaming
 * @date 2024/12/25
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ExamineRecordInfoVO extends SimpleCrmInfo {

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
     * 创建时间
     **/
    private Date createTime;

    /**
     * 修改时间
     **/
    private Date updateTime;

    /**
     * 批次ID
     **/
    private String batchId;
}
