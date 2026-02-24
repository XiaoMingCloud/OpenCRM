package com.liujiaming.crm.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
/** 打印模板BO **/
@Data
public class CrmPrintTemplateBO extends PageEntity {

    /**
     * 类型
     **/
    private Integer type;

}
