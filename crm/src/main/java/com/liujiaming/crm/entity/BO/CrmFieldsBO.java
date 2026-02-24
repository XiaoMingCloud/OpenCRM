package com.liujiaming.crm.entity.BO;

import lombok.Data;
import lombok.ToString;

/**
 * @author liujiaming
 * 保存字段
 */
@Data
@ToString
/** CrmFields查询对象 **/
public class CrmFieldsBO {

    /**
     * 标签 1 线索 2 客户 3 联系人 4 产品 5 商机 6 合同 7回款8.回款计划 18 发票
     **/
    private Integer label;

    /**
     * 更新时间
     **/
    private String updateTime;

    /**
     * 名称
     **/
    private String name;
}
