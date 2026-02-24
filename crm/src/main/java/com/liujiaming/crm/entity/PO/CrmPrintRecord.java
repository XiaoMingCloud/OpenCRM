package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 打印记录表
 * </p>
 *
 * @author liujiaming
 * @since 2024-07-31
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_print_record")
/** CrmPrintRecord对象 **/
public class CrmPrintRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 记录id
     **/
    @TableId(value = "record_id", type = IdType.AUTO)
    private Integer recordId;

    private Integer crmType;

    private Integer typeId;

    /**
     * 模板id
     **/
    private Integer templateId;

    /**
     * 模板名称
     **/
    @TableField(exist = false)
    private String templateName;

    /**
     * 打印记录
     **/
    private String recordContent;

    /**
     * 创建人id
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 创建人名称
     **/
    @TableField(exist = false)
    private String createUserName;


}
