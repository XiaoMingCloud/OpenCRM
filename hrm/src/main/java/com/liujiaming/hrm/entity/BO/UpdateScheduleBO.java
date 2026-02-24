package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateScheduleBO {

    /**
     * 考核项id
     **/
    private Integer segId;

    /**
     * 目标进度
     **/
    private Integer schedule;

    /**
     * 完成情况说明
     **/
    private String explainDesc;
}
