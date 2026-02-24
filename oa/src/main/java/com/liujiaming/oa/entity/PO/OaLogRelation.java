package com.liujiaming.oa.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 日志关联业务表
 * </p>
 *
 * @author liujiaming
 * @since 2024-07-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_oa_log_relation")
/** OaLogRelation对象 **/
public class OaLogRelation implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 日志关联业务表
     **/
    @TableId(value = "r_id", type = IdType.AUTO)
    private Integer rId;

    /**
     * 日志ID
     **/
    private Integer logId;

    /**
     * 客户IDs
     **/
    private String customerIds;

    /**
     * 联系人IDs
     **/
    private String contactsIds;

    /**
     * 商机IDs
     **/
    private String businessIds;

    /**
     * 合同IDs
     **/
    private String contractIds;

    /**
     * 状态1可用
     **/
    private Integer status;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;


}
