package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 客户扩展字段数据表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_employee_contacts_data")
/** HrmEmployeeContactsData对象 **/
public class HrmEmployeeContactsData implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    private Integer fieldId;

    private Integer labelGroup;

    /**
     * 字段名称
     **/
    private String name;

    /**
     * 字段值
     **/
    private String fieldValue;

    /**
     * 字段值描述
     **/
    private String fieldValueDesc;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * contacts_id
     **/
    private Integer contactsId;


    /**
     * 字段类型
     **/
    @TableField(exist = false)
    private Integer type;

}
