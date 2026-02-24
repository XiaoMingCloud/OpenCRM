package com.liujiaming.hrm.entity.VO;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
public class EvaluatoResultVO extends SimpleHrmEmployeeVO {
    /**
     * 权重
     **/
    private BigDecimal weight;

    /**
     * 评分
     **/
    private BigDecimal score;

    /**
     * 考核等级id
     **/
    private Integer levelId;

    /**
     * 考核等级
     **/
    private String levelName;

    /**
     * 评语
     **/
    private String evaluate;

    /**
     * 0 未评定 1 已评定
     **/
    private Integer status;

    /**
     * 创建时间
     **/
    private Date createTime;
}
