package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VerifyUniqueBO {

    /**
     * 字段id
     **/
    private Integer fieldId;

    /**
     * 值
     **/
    private String value;

    private Integer id;
    /**
     * 状态
     **/
    private Integer status = 0;

}
