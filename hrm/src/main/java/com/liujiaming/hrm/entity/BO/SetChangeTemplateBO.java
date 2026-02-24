package com.liujiaming.hrm.entity.BO;

import com.liujiaming.hrm.entity.VO.ChangeSalaryOptionVO;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SetChangeTemplateBO {

    private Integer id;

    /**
     * 模板名称
     **/
    private String templateName;

    /**
     * 定薪项
     **/
    private List<ChangeSalaryOptionVO> value;

}
