package com.liujiaming.crm.entity.BO;

import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString
/** 字段验证对象 **/
public class CrmFieldVerifyBO {

    /**
     * 字段ID
     **/
    private Integer fieldId;

    /**
     * 值
     **/
    private String value;

    /**
     * batchId
     **/
    private String batchId;

    /**
     * 状态
     **/
    private Integer status = 0;

    /**
     * 负责人
     **/
    private String ownerUserName;

    /**
     * 公海名称
     **/
    private List<String> poolNames;
}
