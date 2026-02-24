package com.liujiaming.crm.entity.BO;

import lombok.Data;
import lombok.ToString;

/**
 * @author Administrator
 */
@Data
@ToString
/** crm联系人保存对象 **/
public class CrmBusinessStatusBO {

    /**
     * 商机ID
     **/
    private Integer businessId;

    /**
     * 商机状态ID
     **/
    private Integer statusId;

    /**
     * 1 赢单 2 输单 3 无效
     **/
    private Integer isEnd;

    private String statusRemark;
}
