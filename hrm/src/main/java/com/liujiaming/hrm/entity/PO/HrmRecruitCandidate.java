package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import javax.validation.constraints.Min;
import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 招聘候选人表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_recruit_candidate")
/** HrmRecruitCandidate对象 **/
public class HrmRecruitCandidate implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 候选人id
     **/
    @TableId(value = "candidate_id", type = IdType.AUTO)
    private Integer candidateId;

    /**
     * 候选人名称
     **/
    private String candidateName;

    /**
     * 手机
     **/
    private String mobile;

    /**
     * 性别 1男 2女
     **/
    private Integer sex;

    /**
     * 年龄
     **/
    @Min(value = 0, message = "年龄必须大于等于0")
    private Integer age;

    /**
     * 邮箱
     **/
    private String email;

    /**
     * 职位id
     **/
    private Integer postId;

    /**
     * 面试轮次
     **/
    private Integer stageNum;

    /**
     * 工作年限
     **/
    @Min(value = 0, message = "工作年限必须大于等于0")
    private Integer workTime;

    /**
     * 学历 1小学 2初中 3高中 4大专 5本科 6硕士 7博士
     **/
    private Integer education;

    /**
     * 毕业院校
     **/
    private String graduateSchool;

    /**
     * 最近工作单位
     **/
    private String latestWorkPlace;

    /**
     * 招聘渠道
     **/
    private Integer channelId;

    /**
     * 备注
     **/
    private String remark;

    /**
     * 候选人状态 1 新候选人 2初选通过 3安排面试 4面试通过 5已发offer 6待入职 7已淘汰 8已入职
     **/
    private Integer status;

    /**
     * 淘汰原因
     **/
    private String eliminate;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 创建人id
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 状态更新时间
     **/
    private Date statusUpdateTime;

    /**
     * 入职时间
     **/
    private Date entryTime;

    /**
     * 批次id
     **/
    private String batchId;


    /**
     * 职位名称
     **/
    @TableField(exist = false)
    private String postName;

    /**
     * 招聘渠道名称
     **/
    @TableField(exist = false)
    private String channelName;


}
