package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 负责人变更记录表
 * </p>
 *
 * @author liujiaming
 * @since 2024-08-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_owner_record")
/** CrmOwnerRecord对象 **/
public class CrmOwnerRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "record_id", type = IdType.AUTO)
    private Integer recordId;

    /**
     * 对象id
     **/
    private Integer typeId;

    /**
     * 对象类型
     **/
    private Integer type;

    /**
     * 上一负责人
     **/
    private Long preOwnerUserId;

    /**
     * 接手负责人
     **/
    private Long postOwnerUserId;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;


}
