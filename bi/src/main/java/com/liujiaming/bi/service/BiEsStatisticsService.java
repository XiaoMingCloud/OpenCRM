package com.liujiaming.bi.service;

import com.alibaba.fastjson.JSONObject;
import com.liujiaming.core.utils.BiTimeUtil;

import java.util.List;

/**
 * @author liujiaming
 * @date 2024/12/1
 */
public interface BiEsStatisticsService {

    /**
     * 获取统计客户信息
     *
     * @param timeEntity
     * @param isNeedDealNum 是否交易成功
     * @return java.util.List<com.alibaba.fastjson.JSONObject>
     * @date 2024/12/1 10:58
     **/
    List<JSONObject> getStatisticsCustomerInfo(BiTimeUtil.BiTimeEntity timeEntity, boolean isNeedDealNum);


    /**
     * 统计结果合并
     *
     * @param customerNumList
     * @param dealNumList
     * @return java.util.List<com.alibaba.fastjson.JSONObject>
     * @date 2024/12/1 10:58
     **/
    public List<JSONObject> mergeJsonObjectList(List<JSONObject> customerNumList, List<JSONObject> dealNumList);
}
