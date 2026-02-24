package com.liujiaming.hrm.entity.VO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
/** 状态数量统计 **/
public class StatusNumVO {

    /**
     * 状态名称
     **/
    private String label;

    /**
     * 状态
     **/
    private Integer status;

    /**
     * 数量
     **/
    private Integer count;
}
