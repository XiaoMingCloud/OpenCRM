package com.liujiaming.crm.entity.BO;

import com.liujiaming.core.feign.crm.entity.BiParams;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author liujiaming
 * @date 2024/8/27
 */
@EqualsAndHashCode(callSuper = true)
@Data
/** 通话记录BO **/
public class CallRecordBO extends BiParams {

    /**
     * 通话时长(秒)
     **/
    private Long talkTime;

    private String talkTimeCondition;
}
