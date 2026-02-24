package com.liujiaming.crm.entity.VO;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.liujiaming.crm.entity.PO.CrmExamineStep;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
public class CrmQueryAllExamineVO {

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
    @JsonProperty("deptList")
    private Object deptIds;

    /**
     * 员工ID
     **/
    @JsonProperty("userList")
    private Object userIds;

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
    @TableField(fill = FieldFill.UPDATE)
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


    /**
     * 修改人
     **/
    private String updateUserName;

    /**
     * 创建人
     **/
    private String createUserName;

    /**
     * 审核步骤
     **/
    private List<CrmExamineStep> stepList;

}
