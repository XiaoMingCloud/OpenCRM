package com.liujiaming.core.feign.jxc.entity;

import com.alibaba.fastjson.JSONObject;
import lombok.Data;
import lombok.ToString;

/**
 * @author liujiaming
 * @date 2024/9/7
 */
@Data
@ToString
/** JxcExamine对象 **/
public class JxcExamine {

    private Integer categoryType;

    /**
     * 审核类型
     **/
    private Integer examineType;

    private JSONObject examineObj;

    /**
     * 负责人
     **/
    private Long ownerUserId;
}
