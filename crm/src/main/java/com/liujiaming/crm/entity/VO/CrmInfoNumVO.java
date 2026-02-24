package com.liujiaming.crm.entity.VO;

import lombok.Data;

@Data
/** crm详情页数量VO **/
public class CrmInfoNumVO {

    /**
     * 商机数量
     **/
    private Integer businessCount;

    /**
     * 呼叫记录数量
     **/
    private Integer callRecordCount;

    /**
     * 联系人数量
     **/
    private Integer contactCount;

    /**
     * 合同数量
     **/
    private Integer contractCount;

    /**
     * 文件数量
     **/
    private Integer fileCount;

    /**
     * 发票数量
     **/
    private Integer invoiceCount;

    /**
     * 团队成员数量
     **/
    private Integer memberCount;

    /**
     * 回款数量
     **/
    private Integer receivablesCount;

    /**
     * 回访数量
     **/
    private Integer returnVisitCount;

    /**
     * 商品数量
     **/
    private Integer productCount;
}
