package com.liujiaming.core.feign.admin.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @author liujiaming
 */
@Data
/** 呼叫中心用户 **/
public class CallUser implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户ID列表
     **/
    private List<Long> userIds;

    /**
     * 状态
     **/
    private Integer state;

    /**
     * 软呼还是硬呼
     **/
    private Integer hisUse;
}
