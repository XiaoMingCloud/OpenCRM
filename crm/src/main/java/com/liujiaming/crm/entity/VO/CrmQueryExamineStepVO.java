package com.liujiaming.crm.entity.VO;

import com.liujiaming.crm.entity.PO.CrmExamine;
import com.liujiaming.crm.entity.PO.CrmExamineStep;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
/** 审批返回对象 **/
public class CrmQueryExamineStepVO extends CrmExamine {

    /**
     * 审批用户
     **/
    private Long examineUser;

    /**
     * 审批用户名称
     **/
    private String examineUserName;

    /**
     * 审批步骤
     **/
    private List<CrmExamineStep> stepList;
}
