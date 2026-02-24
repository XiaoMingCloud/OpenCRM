package com.liujiaming.oa.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import com.liujiaming.core.feign.admin.entity.SimpleDept;
import com.liujiaming.core.feign.admin.entity.SimpleUser;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 审批类型表
 * </p>
 *
 * @author liujiaming
 * @since 2024-07-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_oa_examine_category")
/** OaExamineCategory对象 **/
public class OaExamineCategory implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "category_id", type = IdType.AUTO)
    private Integer categoryId;

    /**
     * 名称
     **/
    private String title;

    /**
     * 描述
     **/
    private String remarks;

    /**
     * 图标
     **/
    private String icon;

    /**
     * 1 普通审批 2 请假审批 3 出差审批 4 加班审批 5 差旅报销 6 借款申请 0 自定义审批
     **/
    private Integer type;

    /**
     * 创建人ID
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 1启用，0禁用
     **/
    private Integer status;

    /**
     * 1为系统类型，不能删除
     **/
    private Integer isSys;

    /**
     * 1固定2自选
     **/
    private Integer examineType;

    /**
     * 可见范围（员工）
     **/
    private String userIds;

    /**
     * 可见范围（部门）
     **/
    private String deptIds;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 更新时间
     **/
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    /**
     * 1已删除
     **/
    private Integer isDeleted;

    /**
     * 删除时间
     **/
    private Date deleteTime;

    /**
     * 删除人ID
     **/
    private Long deleteUserId;


    @TableField(exist = false)
    private List<OaExamineStep> stepList;

    @TableField(exist = false)
    private List<SimpleUser> userList;

    @TableField(exist = false)
    private List<SimpleDept> deptList;

}
