package com.liujiaming.crm.entity.BO;

import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
 * @author liujiaming
 * 业务关联对象
 */
@Data
@ToString
/** 业务关联对象 **/
public class CrmRelevanceBusinessBO {

    /**
     * 业务ID
     **/
    private Integer businessId;

    /**
     * 关联对象列表
     **/
    private List<Integer> contactsIds;
}
