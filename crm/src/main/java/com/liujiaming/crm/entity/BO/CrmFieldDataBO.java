package com.liujiaming.crm.entity.BO;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * <p>
 * crm自定义字段
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-27
 */
@Data
@EqualsAndHashCode(callSuper = false)
/** crm自定义字段 **/
public class CrmFieldDataBO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     **/
    private Integer id;

    /**
     * 字段Id
     **/
    private Integer fieldId;

    /**
     * 字段名称
     **/
    private String name;

    /**
     * 字段值
     **/
    private String value;

    /**
     * batchId
     **/
    private String batchId;

    /**
     * 对应主表ID
     **/
    private String typeId;

    /**
     * 字段类型
     **/
    private Integer type;

}
