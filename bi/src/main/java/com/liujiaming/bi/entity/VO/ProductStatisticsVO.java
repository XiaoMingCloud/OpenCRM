package com.liujiaming.bi.entity.VO;

import lombok.Data;

import java.math.BigDecimal;

@Data
/** 产品销售情况统计VO **/
public class ProductStatisticsVO {

    /**
     * 产品ID
     **/
    private Integer productId;

    /**
     * 产品名称
     **/
    private String productName;

    /**
     * 产品分类名称
     **/
    private String categoryName;

    /**
     * 数量合计
     **/
    private Integer num;

    /**
     * 合同数
     **/
    private Integer contractNum;

    /**
     * 订单产品小计
     **/
    private BigDecimal total;

    /**
     * 数量
     **/
    private Integer count;
}
