package com.liujiaming.oa.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 日程表
 * </p>
 *
 * @author liujiaming
 * @since 2024-07-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_oa_event")
/** OaEvent对象 **/
public class OaEvent implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "event_id", type = IdType.AUTO)
    private Integer eventId;

    /**
     * 标题
     **/
    private String title;

    /**
     * 日程类型
     **/
    private Integer typeId;

    /**
     * 开始时间
     **/
    private Date startTime;

    /**
     * 结束时间
     **/
    private Date endTime;

    /**
     * 参与人
     **/
    private String ownerUserIds;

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
     * 重复类型 1从不重复 2每天 3每周 4每月 5每年
     **/
    private Integer repetitionType;

    /**
     * 重复频率
     **/
    private Integer repeatRate;

    /**
     * 3:周/4:月
     **/
    private String repeatTime;

    /**
     * 结束类型 1从不 2重复次数 3结束日期
     **/
    private Integer endType;

    /**
     * 2:次数/3:时间
     **/
    private String endTypeConfig;

    /**
     * 循环开始时间
     **/
    private Date repeatStartTime;

    /**
     * 循环结束时间
     **/
    private Date repeatEndTime;

    private String batchId;


    /**
     * 颜色
     **/
    @TableField(exist = false)
    private String color;


}
