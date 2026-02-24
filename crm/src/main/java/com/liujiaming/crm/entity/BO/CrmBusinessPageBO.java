package com.liujiaming.crm.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;


@Data
@EqualsAndHashCode(callSuper = true)
@ToString
/** 联系人下查询商机 **/
public class CrmBusinessPageBO extends PageEntity {

    /**
     * 联系人id
     **/
    private Integer contactsId;
}
