package com.liujiaming.admin.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class QuerySysLogBO extends PageEntity {

    /**
     * 开始时间
     **/
    private String startTime;

    /**
     * 结束时间
     **/
    private String endTime;

    /**
     * 模块 [admin crm oa work hrm jxc]
     **/
    private String model;

    /**
     * 子模块
     **/
    private List<Integer> subModelLabels;

    /**
     * 用户id
     **/
    private List<Long> userIds;

    /**
     * 类型 1 数据操作日志 2 系统操作日志
     **/
    private Integer type;
}
