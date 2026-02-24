package com.liujiaming.hrm.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BasePageBO extends PageEntity {
    /**
     * 0 待填写 1 已填写
     **/
    private Integer status;
    private String search;
    private Integer appraisalId;
}
