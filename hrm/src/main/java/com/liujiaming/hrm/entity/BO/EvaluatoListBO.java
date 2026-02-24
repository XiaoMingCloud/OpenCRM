package com.liujiaming.hrm.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EvaluatoListBO extends PageEntity {

    /**
     * 0 待评定 1 已评定
     **/
    private Integer status;
    /**
     * 绩效id
     **/
    private Integer appraisalId;
    private String search;
}
