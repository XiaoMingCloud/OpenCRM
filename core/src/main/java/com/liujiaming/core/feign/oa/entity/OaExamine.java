package com.liujiaming.core.feign.oa.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * 审批表
 * </p>
 *
 * @author liujiaming
 * @since 2024-07-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_oa_examine")
/** OaExamine对象 **/
public class OaExamine implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "examine_id", type = IdType.AUTO)
    private Integer examineId;

    /**
     * 审批类型
     **/
    private Integer categoryId;

    /**
     * 内容
     **/
    private String content;

    /**
     * 备注
     **/
    private String remark;

    /**
     * 审批状态
     **/
    private Integer examineStatus;

    /**
     * 请假类型
     **/
    private String typeId;

    /**
     * 差旅、报销总金额
     **/
    private BigDecimal money;

    /**
     * 开始时间
     **/
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    /**
     * 结束时间
     **/
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /**
     * 时长
     **/
    private BigDecimal duration;

    /**
     * 创建人ID
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /**
     * 更新时间
     **/
    @TableField(fill = FieldFill.UPDATE)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    /**
     * 附件批次id
     **/
    private String batchId;

    /**
     * 审批记录id
     **/
    private Integer examineRecordId;

}
