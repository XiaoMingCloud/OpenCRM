package com.liujiaming.hrm.entity.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
/** 计算薪资随想 **/
public class ComputeSalaryDTO {

    private Integer id;

    /**
     * code
     **/
    private Integer code;

    /**
     * 父code
     **/
    private Integer parentCode;

    /**
     * 值
     **/
    private String value;

    /**
     * 0 减 1 加
     **/
    private Integer isPlus;

    /**
     * 是否计税
     **/
    private Integer isTax;

    /**
     * 是否固定
     **/
    private Integer isFixed;

    /**
     * 薪资项名称
     **/
    private String name;

    /**
     * 是否参与薪资计算
     **/
    private Integer isCompute;


}
