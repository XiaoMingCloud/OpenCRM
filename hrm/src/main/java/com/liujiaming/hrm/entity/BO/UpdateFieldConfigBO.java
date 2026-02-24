package com.liujiaming.hrm.entity.BO;

import lombok.Data;

@Data
public class UpdateFieldConfigBO {

    /**
     * 字段id
     **/
    private Integer id;

    /**
     * 字段排序
     **/
    private Integer sort;

    /**
     * 用户id
     **/
    private Long userId;

    /**
     * 是否隐藏 0、不隐藏 1、隐藏
     **/
    private Integer isHide;

    /**
     * 字段宽度
     **/
    private Integer width;
}
