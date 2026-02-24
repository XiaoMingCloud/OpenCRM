package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 面试表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_recruit_interview")
/** HrmRecruitInterview对象 **/
public class HrmRecruitInterview implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 面试id
     **/
    @TableId(value = "interview_id", type = IdType.AUTO)
    private Integer interviewId;

    /**
     * 候选人id
     **/
    private Integer candidateId;

    /**
     * 面试方式 1现场面试 2电话面试 3视频面试
     **/
    @TableField(value = "type", updateStrategy = FieldStrategy.IGNORED)
    private Integer type;

    /**
     * 面试轮次
     **/
    private Integer stageNum;

    /**
     * 面试官id
     **/
    @TableField(value = "interview_employee_id", updateStrategy = FieldStrategy.IGNORED)
    private Integer interviewEmployeeId;

    /**
     * 其他面试官
     **/
    @TableField(value = "other_interview_employee_ids", updateStrategy = FieldStrategy.IGNORED)
    private String otherInterviewEmployeeIds;

    /**
     * 面试时间
     **/
    private Date interviewTime;

    /**
     * 面试地址
     **/
    private String address;

    /**
     * 备注
     **/
    private String remark;

    /**
     * 面试情况 1面试未完成 2面试通过 3面试未通过 4 面试取消
     **/
    private Integer result;

    /**
     * 评价
     **/
    private String evaluate;

    /**
     * 取消原因
     **/
    private String cancelReason;

    /**
     * 创建人id
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;


}
