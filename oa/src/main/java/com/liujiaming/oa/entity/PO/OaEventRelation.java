package com.liujiaming.oa.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 日程关联业务表
 * </p>
 *
 * @author liujiaming
 * @since 2024-07-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_oa_event_relation")
/** OaEventRelation对象 **/
public class OaEventRelation implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 日程关联业务表
     **/
    @TableId(value = "eventrelation_id", type = IdType.AUTO)
    private Integer eventrelationId;

    /**
     * 日程ID
     **/
    private Integer eventId;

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
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;


}
