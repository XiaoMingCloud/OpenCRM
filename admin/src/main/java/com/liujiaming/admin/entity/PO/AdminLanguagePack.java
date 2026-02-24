package com.liujiaming.admin.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 语言包表
 * </p>
 *
 * @author liujiaming
 * @since 2024-12-05
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_admin_language_pack")
/** AdminLanguagePack对象 **/
public class AdminLanguagePack implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 语言包id
     **/
    @TableId(value = "language_pack_id", type = IdType.AUTO)
    private Integer languagePackId;

    /**
     * 语言包名称
     **/
    private String languagePackName;

    /**
     * 语言包内容
     **/
    private String languagePackContext;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 创建人ID
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 更新时间
     **/
    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;
}
