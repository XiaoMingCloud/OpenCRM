package com.liujiaming.core.feign.oa.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 审核记录表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-15
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_oa_examine_record")
/** OaExamineRecord对象 **/
public class OaExamineRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 审核记录ID
     **/
    @TableId(value = "record_id", type = IdType.AUTO)
    private Integer recordId;

    /**
     * 审批ID
     **/
    private Integer examineId;

    /**
     * 当前进行的审批步骤ID
     **/
    private Integer examineStepId;

    /**
     * 审核状态 0 未审核 1 审核通过 2 审核拒绝 3 审核中 4 已撤回
     **/
    private Integer examineStatus;

    /**
     * 创建人
     **/
    private Long createUser;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /**
     * 审核备注
     **/
    private String remarks;

    @TableField(exist = false)
    private List<ExamineLogUserVO> userList;


}
