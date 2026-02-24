package com.liujiaming.crm.entity.BO;

import lombok.Data;
import lombok.ToString;

/**
 * @author Administrator
 */
@Data
@ToString
/** crm首要联系人BO对象 **/
public class CrmFirstContactsBO {

    /**
     * 联系人ID
     **/
    private Integer contactsId;

    /**
     * 客户ID
     **/
    private Integer customerId;

    /**
     * 商机ID
     **/
    private Integer businessId;
}
