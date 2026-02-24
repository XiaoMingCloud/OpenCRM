package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TargetConfirmBO {

    /**
     * 员工绩效id
     **/
    private Integer employeeAppraisalId;

    /**
     * 状态 1 提交 2 驳回目标
     **/
    private Integer status;

    /**
     * 驳回原因
     **/
    private String rejectReason;
}
