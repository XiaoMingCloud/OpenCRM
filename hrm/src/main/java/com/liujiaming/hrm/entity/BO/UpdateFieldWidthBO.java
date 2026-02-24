package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UpdateFieldWidthBO {

    /**
     * 字段id
     **/
    private Integer fieldId;

    /**
     * 宽度
     **/
    private Integer width;
}
