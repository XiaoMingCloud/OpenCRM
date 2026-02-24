package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 营销数据表
 * </p>
 *
 * @author liujiaming
 * @since 2024-08-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_marketing_info")
/** CrmMarketingInfo对象 **/
public class CrmMarketingInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
     **/
    @TableId(value = "r_id", type = IdType.AUTO)
    private Integer rId;

    /**
     * 关联ID
     **/
    private Integer marketingId;

    /**
     * 0未同步  1同步成功  2同步失败
     **/
    private Integer status;

    /**
     * 营销内容填写字段内容
     **/
    private String fieldInfo;

    /**
     * 设备号
     **/
    private String device;

    /**
     * 关联ID
     **/
    private Long ownerUserId;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;


}
