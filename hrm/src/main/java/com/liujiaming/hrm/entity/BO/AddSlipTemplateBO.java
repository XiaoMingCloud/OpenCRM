package com.liujiaming.hrm.entity.BO;

import com.liujiaming.hrm.entity.PO.HrmSalarySlipTemplateOption;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotEmpty;
import java.util.List;

@Getter
@Setter
public class AddSlipTemplateBO {
    private static final long serialVersionUID = 1L;

    /**
     * 模板名称
     **/
    @NotEmpty(message = "模板名称不能为空")
    private String templateName;

    /**
     * 是否隐藏空的工资项 0 不隐藏 1 隐藏
     **/
    private Integer hideEmpty;

    /**
     * 工资条模板项
     **/
    private List<HrmSalarySlipTemplateOption> slipTemplateOption;

}
