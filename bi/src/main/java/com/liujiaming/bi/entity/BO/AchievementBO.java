package com.liujiaming.bi.entity.BO;

import lombok.Data;

/**
 * 业绩目标查询BO
 **/
@Data
public class AchievementBO {

    /**
     * 年份
     **/
    private String year;

    /**
     * 状态
     **/
    private Integer status;

    /**
     * 类型
     **/
    private Integer type;

    /**
     * 部门ID
     **/
    private Integer deptId;

    /**
     * 用户ID
     **/
    private Long userId;
}
