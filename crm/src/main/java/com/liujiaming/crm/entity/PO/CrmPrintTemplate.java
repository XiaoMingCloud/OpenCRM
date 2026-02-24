package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 打印模板表
 * </p>
 *
 * @author liujiaming
 * @since 2024-06-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_print_template")
/** CrmPrintTemplate对象 **/
public class CrmPrintTemplate implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 记录id
     **/
    @TableId(value = "template_id ", type = IdType.AUTO)
    private Integer templateId;

    /**
     * 模板名称
     **/
    private String templateName;

    /**
     * 关联对象
     **/
    private Integer type;

    /**
     * 模板
     **/
    private String content;

    /**
     * 创建人id
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 创建人名称
     **/
    @TableField(exist = false)
    private String createUserName;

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
