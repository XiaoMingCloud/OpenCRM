package com.liujiaming.crm.entity.VO;

import lombok.Data;

import java.util.List;

@Data
/** 查询字段列表 **/
public class CrmPrintFieldVO {

    private List<CrmModelFiledVO> business;

    private List<CrmModelFiledVO> contract;

    private List<CrmModelFiledVO> contacts;

    private List<CrmModelFiledVO> receivables;

    private List<CrmModelFiledVO> customer;

    private List<CrmModelFiledVO> product;
}
