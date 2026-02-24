package com.liujiaming.crm.entity.BO;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
/** crm审核对象 **/
public class CrmAuditExamineBO {

    /**
     * 审核记录ID
     **/
    private Integer recordId;

    /**
     * 审核状态
     **/
    private Integer status;

    /**
     * 相关审核ID
     **/
    private Integer id;

    /**
     * 审核备注
     **/
    private String remarks;

    /**
     * 下一审批人ID
     **/
    private Long nextUserId;

    /**
     * 负责人ID
     **/
    private Long ownerUserId;
}
