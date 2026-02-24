package com.liujiaming.admin.entity.VO;

import lombok.Data;
import lombok.ToString;

/**
 * @author liujiaming
 * 云平台账号配置
 */
@ToString
@Data
/** 云平台账号配置 **/
public class CloudConfigVO {

    /**
     * 开始时间
     **/
    private String startTime;

    /**
     * 结束时间
     **/
    private String endTime;

    /**
     * 可用人数
     **/
    private Integer allNum;

    /**
     * 创建时间
     **/
    private String createTime;

    /**
     * 已使用人数
     **/
    private Integer usingNum;
}
