package com.liujiaming.oa.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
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
    private Date startTime;

    /**
     * 结束时间
     **/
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
    private Date createTime;

    /**
     * 更新时间
     **/
    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;

    /**
     * 附件批次id
     **/
    private String batchId;


    /**
     * 审核记录ID
     **/
    private Integer examineRecordId;

    /**
     * 审批状态
     **/
    private Integer examineStatus;

}
