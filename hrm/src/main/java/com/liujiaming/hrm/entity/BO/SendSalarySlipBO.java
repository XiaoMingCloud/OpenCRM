package com.liujiaming.hrm.entity.BO;

import com.liujiaming.hrm.entity.PO.HrmSalarySlipTemplateOption;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SendSalarySlipBO {

    private List<Integer> sEmpRecordIds;

    /**
     * 是否全部发放
     **/
    private Boolean isAll;

    /**
     * 是否隐藏空的工资项 0 不隐藏 1 隐藏
     **/
    private Integer hideEmpty;

    /**
     * 工资条模板项
     **/
    private List<HrmSalarySlipTemplateOption> slipTemplateOption;

    /**
     * 员工名称
     **/
    private String employeeName;

    /**
     * 部门名称
     **/
    private Integer deptId;

    /**
     * 发送状态 0 未发送 1 已发送
     **/
    private Integer sendStatus;


}
