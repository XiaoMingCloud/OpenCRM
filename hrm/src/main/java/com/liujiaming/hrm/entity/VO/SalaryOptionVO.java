package com.liujiaming.hrm.entity.VO;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 系统薪资项
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-26
 */
@Data
public class SalaryOptionVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 薪资项编码
     **/
    private Integer code;

    /**
     * 薪资项父编码
     **/
    private Integer parentCode;

    /**
     * 名称
     **/
    private String name;

    /**
     * 备注
     **/
    private String remarks;

    /**
     * 是否固定 0 否 1 是
     **/
    private Integer isFixed;

    /**
     * 是否加项 0 减 1 加
     **/
    private Integer isPlus;

    /**
     * 是否计税 0 否 1 是
     **/
    private Integer isTax;

    /**
     * 是否展示 0 否 1 是
     **/
    private Integer isShow;

    /**
     * 是否参与薪资计算 0 否 1 是
     **/
    private Integer isCompute;

    /**
     * 是否开启 0 否 1 是
     **/
    private Integer isOpen;


    /**
     * 薪资子项
     **/
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<SalaryOptionVO> children;


}
