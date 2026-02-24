package com.liujiaming.admin.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Data;

@Data
/** 消息列表查询对象 **/
public class AdminMessageQueryBO extends PageEntity {

    /**
     * 是否已读
     **/
    private Integer isRead;

    /**
     * label 消息大类 1 任务 2 日志 3 oa审批 4公告 5 日程 6 crm消息
     **/
    private Integer label;

    /**
     * 用户ID
     **/
    private Long userId;

    /**
     * type
     **/
    private Integer type;
}
