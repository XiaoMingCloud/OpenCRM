package com.liujiaming.work.entity.VO;

import lombok.Data;

import java.util.Date;

/**
 * @author liujiaming
 */
@Data
/** 任务活动日志信息 **/
public class WorkTaskLogVO {

    /**
     * 任务活动日志id
     **/
    private Integer logId;

    /**
     * 内容
     **/
    private String content;

    /**
     * 创建时间
     **/
    private Date createTime;

    /**
     * 操作人头像
     **/
    private String img;

    /**
     * 操作人姓名
     **/
    private String realname;
}
