package com.liujiaming.oa.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 工作日志表
 * </p>
 *
 * @author liujiaming
 * @since 2024-07-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_oa_log")
/** OaLog对象 **/
public class OaLog implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "log_id", type = IdType.AUTO)
    private Integer logId;

    /**
     * 日志类型（1日报，2周报，3月报）
     **/
    private Integer categoryId;

    /**
     * 日志标题
     **/
    private String title;

    /**
     * 日志内容
     **/
    private String content;

    /**
     * 明日工作内容
     **/
    private String tomorrow;

    /**
     * 遇到问题
     **/
    private String question;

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
     * 通知人
     **/
    private String sendUserIds;

    /**
     * 通知部门
     **/
    private String sendDeptIds;

    /**
     * 已读人
     **/
    private String readUserIds;

    /**
     * 文件批次ID
     **/
    private String batchId;


}
