package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 角色字段授权表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-22
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@NoArgsConstructor
@TableName("xiaomingcloud_crm_role_field")
/** CrmRoleField对象 **/
public class CrmRoleField implements Serializable {

    private static final long serialVersionUID = 1L;
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    /**
     * 角色id
     **/
    private Integer roleId;
    /**
     * crm模块
     **/
    private Integer label;
    @TableField(exist = false)
    /** 字段类型 **/
    private Integer type;
    /**
     * 字段id
     **/
    private Integer fieldId;
    /**
     * 字段标识
     **/
    private String fieldName;
    /**
     * 字段名称
     **/
    private String name;
    /**
     * 权限 1不可编辑不可查看 2可查看不可编辑 3可编辑可查看
     **/
    private Integer authLevel;
    /**
     * 操作权限 1都可以设置 2只有查看权限可设置 3只有编辑权限可设置 4都不能设置
     **/
    private Integer operateType;
    /**
     * 掩码类型 0 都不隐藏 1 列表隐藏详情不隐藏 2 都隐藏
     **/
    private Integer maskType;
    /**
     * 0自定义字段 1原始字段 2原始字段但值在data表 3关联表的字段 4系统字段
     **/
    private Integer fieldType;

    public CrmRoleField(Integer label, Integer roleId, String fieldName, String name, Integer authLevel, Integer operateType, Integer fieldType) {
        this.label = label;
        this.roleId = roleId;
        this.fieldName = fieldName;
        this.name = name;
        this.authLevel = authLevel;
        this.operateType = operateType;
        this.fieldType = fieldType;
        this.maskType = 0;
    }

    public CrmRoleField(Integer label, Integer roleId, String fieldName, String name, Integer authLevel, Integer operateType, Integer fieldType, Integer type) {
        this.label = label;
        this.roleId = roleId;
        this.fieldName = fieldName;
        this.name = name;
        this.authLevel = authLevel;
        this.operateType = operateType;
        this.fieldType = fieldType;
        this.maskType = 0;
        this.type = type;
    }
}
