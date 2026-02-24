package com.liujiaming.oa.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 日程类型
 * </p>
 *
 * @author liujiaming
 * @since 2024-07-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_oa_calendar_type")
/** OaCalendarType对象 **/
public class OaCalendarType implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 日程类型id
     **/
    @TableId(value = "type_id", type = IdType.AUTO)
    private Integer typeId;

    /**
     * 类型名称
     **/
    private String typeName;

    /**
     * 颜色
     **/
    private String color;

    /**
     * 1 系统类型 2 自定义类型
     **/
    private Integer type;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;

    private Integer sort;

    @TableField(exist = false)
    private Boolean select;


}
