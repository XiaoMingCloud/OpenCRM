package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 字段配置表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-19
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_field_config")
/** CrmFieldConfig对象 **/
public class CrmFieldConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
     **/
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 字段名称
     **/
    private String fieldName;

    /**
     * 字段类型
     **/
    private Integer fieldType;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * label
     **/
    private Integer label;


}
