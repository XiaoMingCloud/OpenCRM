package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.liujiaming.core.common.RangeValidated;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * 招聘职位表
 * </p>
 *
 * @author liujiaming
 * @since 2024-06-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_recruit_post")
/** HrmRecruitPost对象 **/
@RangeValidated(minFieldName = {"minSalary", "minAge"}, maxFieldName = {"maxSalary", "maxAge"})
public class HrmRecruitPost implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 职位id
     **/
    @TableId(value = "post_id", type = IdType.AUTO)
    private Integer postId;

    /**
     * 职位名称
     **/
    private String postName;

    /**
     * 部门id
     **/
    private Integer deptId;

    /**
     * 工作性质 1 全职 2实习 3兼职
     **/
    private Integer jobNature;

    /**
     * 工作城市
     **/
    private String city;

    /**
     * 招聘人数
     **/
    private Integer recruitNum;

    /**
     * 招聘原因
     **/
    private String reason;

    /**
     * 工作经验 1不限 2一年以内 3一至三年 4三至五年 5五至十年 6十年以上
     **/
    private Integer workTime;

    /**
     * 学历要求 1不限 2高中及以上 3大专及以上 4本科及以上 5硕士及以上 6博士
     **/
    private Integer educationRequire;

    /**
     * 开始薪资 -1 面议
     **/
    @TableField(value = "min_salary", updateStrategy = FieldStrategy.IGNORED)
    private BigDecimal minSalary;

    /**
     * 结束薪资 -1 面议
     **/
    @TableField(value = "max_salary", updateStrategy = FieldStrategy.IGNORED)
    private BigDecimal maxSalary;

    /**
     * 薪资单位 1 元/年 2 元/月
     **/
    private Integer salaryUnit;

    /**
     * 最小年龄 -1 不限
     **/
    @TableField(value = "min_age", updateStrategy = FieldStrategy.IGNORED)
    private Integer minAge;

    /**
     * 最大年龄 -1 不限
     **/
    @TableField(value = "max_age", updateStrategy = FieldStrategy.IGNORED)
    private Integer maxAge;

    /**
     * 最迟到岗时间
     **/
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    private Date latestEntryTime;

    /**
     * 负责人id
     **/
    private Integer ownerEmployeeId;

    /**
     * 面试官
     **/
    private String interviewEmployeeIds;

    /**
     * 职位描述
     **/
    private String description;

    /**
     * 紧急程度 1紧急 2 一般
     **/
    private Integer emergencyLevel;

    /**
     * 职位类型
     **/
    private Integer postTypeId;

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
     * 批次id
     **/
    private String batchId;

    /**
     * 0 停止  1 启用
     **/
    private Integer status;


    @TableField(exist = false)
    private String deptName;


}
