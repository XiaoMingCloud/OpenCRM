package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 审批流程表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-28
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_examine")
/** CrmExamine对象 **/
public class CrmExamine implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "examine_id", type = IdType.AUTO)
    private Integer examineId;

    /**
     * 1 合同 2 回款 3发票
     **/
    private Integer categoryType;

    /**
     * 审核类型 1 固定审批 2 授权审批
     **/
    private Integer examineType;

    /**
     * 审批流名称
     **/
    private String name;

    /**
     * 图标
     **/
    private String icon;

    /**
     * 部门ID（0为全部）
     **/
    private String deptIds;

    /**
     * 员工ID
     **/
    private String userIds;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 创建人
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 修改时间
     **/
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    /**
     * 修改人
     **/
    private Long updateUserId;

    /**
     * 状态 1 启用 0 禁用 2 删除
     **/
    private Integer status;

    /**
     * 流程说明
     **/
    private String remarks;


}
