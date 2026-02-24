package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import com.liujiaming.core.common.RangeValidated;
import com.liujiaming.core.servlet.upload.FileEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 营销表
 * </p>
 *
 * @author liujiaming
 * @since 2024-08-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_marketing")
/** CrmMarketing对象 **/
@RangeValidated(minFieldName = "startTime", maxFieldName = "endTime", message = "开始时间必须大于结束时间")
public class CrmMarketing implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 营销id
     **/
    @TableId(value = "marketing_id", type = IdType.AUTO)
    private Integer marketingId;

    /**
     * 营销名称
     **/
    private String marketingName;

    /**
     * 1线索  2客户
     **/
    private Integer crmType;

    /**
     * 截止时间
     **/
    private Date endTime;

    /**
     * 关联人员ID
     **/
    private String relationUserId;

    /**
     * 创建人ID
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 1启用  0禁用
     **/
    private Integer status;

    /**
     * 每个客户只能填写次数 0 1
     **/
    private Integer second;

    /**
     * 营销内容填写字段
     **/
    private String fieldDataId;

    /**
     * 浏览数
     **/
    private Integer browse;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 修改时间
     **/
    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;


    /**
     * 开始时间
     **/
    private Date startTime;

    /**
     * 分享数
     **/
    private Integer shareNum;

    /**
     * 提交数
     **/
    private Integer submitNum;

    /**
     * 简介
     **/
    private String synopsis;

    /**
     * 首图id
     **/
    private String mainFileIds;

    private String detailFileIds;

    /**
     * 活动地址
     **/
    private String address;

    /**
     * 活动类型
     **/
    private String marketingType;

    /**
     * 活动金额
     **/
    private BigDecimal marketingMoney;

    @TableField(exist = false)
    private String createUserName;

    @TableField(exist = false)
    private String crmTypeName;

    @TableField(exist = false)
    private List<FileEntity> mainFileList;

    @TableField(exist = false)
    private FileEntity mainFile;


    /**
     * 关联部门ID
     **/
    private String relationDeptId;


}
