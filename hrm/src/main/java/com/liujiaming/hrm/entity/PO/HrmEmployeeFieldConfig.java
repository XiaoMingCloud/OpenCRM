package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 字段排序表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_employee_field_config")
/** HrmEmployeeFieldConfig对象 **/
public class HrmEmployeeFieldConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 字段id
     **/
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 字段排序
     **/
    private Integer sort;

    /**
     * 用户id
     **/
    private Long userId;

    /**
     * 是否隐藏 0、不隐藏 1、隐藏
     **/
    private Integer isHide;

    /**
     * 字段宽度
     **/
    private Integer width;

    private Integer fieldId;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 更新时间
     **/
    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;


}
