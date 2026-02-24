package com.liujiaming.crm.entity.BO;

import com.esotericsoftware.kryo.NotNull;
import com.liujiaming.crm.entity.PO.CrmMarketingField;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author liujiaming
 * @date 2024/12/2
 */
@Data
@NoArgsConstructor
/** MarketingField保存对象 **/
public class MarketingFieldBO {

    /**
     * 审批类型id
     **/
    @NotNull
    private Integer formId;

    /**
     * CrmMarketingField对象列表
     **/
    private List<CrmMarketingField> data;
}
