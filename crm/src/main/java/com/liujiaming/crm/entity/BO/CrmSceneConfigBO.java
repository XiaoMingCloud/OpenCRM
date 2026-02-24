package com.liujiaming.crm.entity.BO;

import lombok.Data;

import java.util.List;

@Data
/** 场景设置BO **/
public class CrmSceneConfigBO {

    /**
     * 正常展示ids
     **/
    private List<Integer> noHideIds;

    /**
     * 隐藏ids
     **/
    private List<Integer> hideIds;

    /**
     * 类型
     **/
    private Integer type;
}
