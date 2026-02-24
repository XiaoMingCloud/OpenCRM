package com.liujiaming.oa.entity.BO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeleteEventBO {
    /**
     * 删除类型 1 只删除本次 2 删除此系列
     **/
    private Integer type;
    /**
     * 删除当前日程时间
     **/
    private Long time;
    /**
     * 日程id
     **/
    private Integer eventId;
    /**
     * 日程批次id
     **/
    private String batchId;
}
