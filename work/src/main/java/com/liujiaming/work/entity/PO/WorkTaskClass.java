package com.liujiaming.work.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 项目任务分类表
 * </p>
 *
 * @author liujiaming
 * @since 2024-06-29
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_work_task_class")
public class WorkTaskClass implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 任务分类表
     **/
    @TableId(value = "class_id", type = IdType.AUTO)
    private Integer classId;

    /**
     * 分类名
     **/
    private String name;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 创建人ID
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 状态1正常
     **/
    private Integer status;

    /**
     * 项目ID
     **/
    private Integer workId;

    /**
     * 排序
     **/
    private Integer orderNum;


}
