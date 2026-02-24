package com.liujiaming.hrm.entity.VO;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class InsuranceSchemeListVO {

    /**
     * 社保方案id
     **/
    private Integer schemeId;

    /**
     * 方案名称
     **/
    private String schemeName;

    /**
     * 参保城市
     **/
    private String city;

    /**
     * 参保类型 1 比例 2 金额
     **/
    private Integer schemeType;

    /**
     * 个人社保
     **/
    private BigDecimal personalInsuranceAmount;

    /**
     * 个人公积金
     **/
    private BigDecimal personalProvidentFundAmount;

    /**
     * 公司社保
     **/
    private BigDecimal corporateInsuranceAmount;

    /**
     * 公司公积金
     **/
    private BigDecimal corporateProvidentFundAmount;

    /**
     * 使用人数
     **/
    private Integer useCount;


}
