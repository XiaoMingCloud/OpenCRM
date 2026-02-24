package com.liujiaming.oa.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 审批关联业务表
 * </p>
 *
 * @author liujiaming
 * @since 2024-07-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_oa_examine_relation")
/** OaExamineRelation对象 **/
public class OaExamineRelation implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 审批关联业务表
     **/
    @TableId(value = "r_id", type = IdType.AUTO)
    private Integer rId;

    /**
     * 审批ID
     **/
    private Integer examineId;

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
