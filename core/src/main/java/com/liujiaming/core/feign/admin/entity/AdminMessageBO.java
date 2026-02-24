package com.liujiaming.core.feign.admin.entity;

import lombok.Data;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@Data
/** 消息业务对象 **/
public class AdminMessageBO {

    /**
     * 消息类型
     **/
    private Integer messageType;

    /**
     * 消息标题
     **/
    private String title;

    /**
     * 消息内容
     **/
    private String content;

    /**
     * 关联业务主键ID
     **/
    private Integer typeId;

    /**
     * 发送人
     **/
    private Long userId;

    /**
     * 接收人列表
     **/
    private List<Long> ids;

    public void setIds(List<Long> ids) {
        HashSet<Long> hashSet = new HashSet<>(ids);
        this.ids = new ArrayList<>(hashSet);
    }
}
