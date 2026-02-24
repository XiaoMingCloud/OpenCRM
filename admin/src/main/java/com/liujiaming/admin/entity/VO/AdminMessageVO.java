package com.liujiaming.admin.entity.VO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
/** 消息数量VO **/
@AllArgsConstructor
@NoArgsConstructor
public class AdminMessageVO {

    /**
     * 全部数量
     **/
    private Integer allCount;

    /**
     * 公告数量
     **/
    private Integer announceCount;

    /**
     * 审批数量
     **/
    private Integer examineCount;

    /**
     * 任务数量
     **/
    private Integer taskCount;

    /**
     * 日志数量
     **/
    private Integer logCount;

    /**
     * CRM数量
     **/
    private Integer crmCount;

    /**
     * 日程数量
     **/
    private Integer eventCount;

    /**
     * 知识库通知数量
     **/
    private Integer knowledgeCount;
    /**
     * HRM通知数量
     **/
    private Integer hrmCount;
    /**
     * 进销存通知数量
     **/
    private Integer jxcCount;
}
