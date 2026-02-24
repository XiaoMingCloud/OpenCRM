package com.liujiaming.crm.entity.VO;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 字段排序表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-19
 */
@Data
@Accessors(chain = true)
/** CrmFieldSort列表对象 **/
public class CrmFieldSortVO implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 主键ID
     **/
    private Integer id;

    /**
     * 字段ID
     **/
    private Integer fieldId;

    /**
     * 字段名称
     **/
    private String fieldName;

    /**
     * 字段类型
     **/
    private String formType;

    /**
     * 展示名称
     **/
    private String name;

    /**
     * 字段类型
     **/
    private Integer type;

    /**
     * 字段宽度
     **/
    private Integer width;


}
