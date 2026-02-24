package com.liujiaming.crm.entity.BO;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liujiaming
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString
/** crm联系人保存对象 **/
public class CrmContactsSaveBO extends CrmModelSaveBO {
    /**
     * 商机ID
     **/
    private Integer businessId;
}
