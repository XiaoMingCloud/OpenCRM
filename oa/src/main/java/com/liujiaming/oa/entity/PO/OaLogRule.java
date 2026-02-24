package com.liujiaming.oa.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import com.liujiaming.core.feign.admin.entity.SimpleUser;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 日志规则表
 * </p>
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_oa_log_rule")
/** OaLogRule对象 **/
public class OaLogRule implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "rule_id", type = IdType.AUTO)
    private Integer ruleId;

    /**
     * 状态 0停用 1启用
     **/
    private Integer status;

    /**
     * 需要提交的员工id，“,”分割
     **/
    private String memberUserId;

    /**
     * 日志类型 1日报 2周报 3月报
     **/
    private Integer type;

    /**
     * 每周需要统计的日期 1-6是周一到周六 7是周日
     **/
    private String effectiveDay;

    /**
     * 开始日期
     **/
    private Integer startDay;

    /**
     * 开始时间
     **/
    private String startTime;

    /**
     * 结束日期
     **/
    private Integer endDay;

    /**
     * 结束时间
     **/
    private String endTime;

    /**
     * 创建人
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;
    @TableField(exist = false)
    private List<SimpleUser> memberUser;


}
