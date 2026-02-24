package com.liujiaming.examine.entity.BO;

import lombok.Data;

@Data
/** crm审核对象 **/
public class ExamineBO {

    /**
     * 审核记录ID
     **/
    private Integer recordId;

    /**
     * 审核流程ID
     **/
    private Integer flowId;

    /**
     * 审核状态   0待审核、1通过、2拒绝、3审核中 4:撤回 5 未提交 6 创建 7 已删除 8 作废 10 忽略 即未启用审批流
     **/
    private Integer status;

    /**
     * 相关审核ID
     **/
    private Integer typeId;

    /**
     * 审核意见
     **/
    private String remarks;

    /**
     * 审核人ID
     **/
    private Long examineUserId;


}
