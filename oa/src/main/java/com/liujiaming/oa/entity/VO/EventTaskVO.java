package com.liujiaming.oa.entity.VO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EventTaskVO {

    /**
     * 任务id
     **/
    private Integer taskId;

    /**
     * 任务名称
     **/
    private String name;

    /**
     * 开始时间
     **/
    private Long startTime;

    /**
     * 结束时间
     **/
    private Long endTime;

    /**
     * 日程类型
     **/
    private Integer eventType;
}
