package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import com.liujiaming.core.feign.admin.entity.SimpleDept;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 商机状态组类别
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-27
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_business_type")
/** CrmBusinessType对象 **/
public class CrmBusinessType implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "type_id", type = IdType.AUTO)
    private Integer typeId;

    /**
     * 标识
     **/
    private String name;

    /**
     * 部门ID
     **/
    private String deptIds;

    /**
     * 部门列表
     **/
    @TableField(exist = false)
    private List<SimpleDept> deptList;

    /**
     * 创建人ID
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 创建人
     **/
    @TableField(exist = false)
    private String createName;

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

    /**
     * 0禁用1启用2删除
     **/
    private Integer status;


    @TableField(exist = false)
    /** 商机阶段列表 **/
    private List<CrmBusinessStatus> statusList;


}
