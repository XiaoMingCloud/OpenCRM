package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 字段操作记录表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-25
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_action_record")
/** CrmActionRecord对象 **/
public class CrmActionRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 操作人ID
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * ip地址
     **/
    private String ipAddress;

    /**
     * 模块类型
     **/
    private Integer types;

    /**
     * 被操作对象ID
     **/
    private Integer actionId;

    /**
     * 对象
     **/
    private String object;

    /**
     * 行为
     **/
    private Integer behavior;

    /**
     * 内容
     **/
    private String content;

    /**
     * 详情
     **/
    private String detail;


}
