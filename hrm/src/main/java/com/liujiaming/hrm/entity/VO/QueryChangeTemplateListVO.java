package com.liujiaming.hrm.entity.VO;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class QueryChangeTemplateListVO {
    private Integer id;

    /**
     * 模板名称
     **/
    private String templateName;

    /**
     * 记录类型 1 定薪 2 调薪
     **/
    private Integer recordType;

    /**
     * 是否默认 0 否 1 是
     **/
    private Integer isDefault;

    /**
     * 定薪项
     **/
    private List<ChangeSalaryOptionVO> value;
}
