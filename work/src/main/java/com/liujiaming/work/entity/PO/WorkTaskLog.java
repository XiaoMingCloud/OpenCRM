package com.liujiaming.work.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 任务日志表
 * </p>
 *
 * @author liujiaming
 * @since 2024-06-29
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_work_task_log")
public class WorkTaskLog implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 项目日志表
     **/
    @TableId(value = "log_id", type = IdType.AUTO)
    private Integer logId;

    /**
     * 操作人ID
     **/
    private Long userId;

    /**
     * 内容
     **/
    private String content;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 状态 4删除
     **/
    private Integer status;

    /**
     * 任务ID
     **/
    private Integer taskId;

    /**
     * 项目ID
     **/
    private Integer workId;


}
