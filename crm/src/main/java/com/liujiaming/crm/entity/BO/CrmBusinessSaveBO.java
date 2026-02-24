package com.liujiaming.crm.entity.BO;

import com.liujiaming.crm.entity.PO.CrmBusinessProduct;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

/**
 * @author liujiaming
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString
/** crm商机保存对象 **/
public class CrmBusinessSaveBO extends CrmModelSaveBO {
    /**
     * 商机关联产品列表
     **/
    private List<CrmBusinessProduct> product = new ArrayList<>();

    /**
     * 联系人ID
     **/
    private Integer contactsId;

}
