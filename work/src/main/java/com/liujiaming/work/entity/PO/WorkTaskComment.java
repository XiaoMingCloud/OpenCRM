package com.liujiaming.work.entity.PO;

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
 * 项目任务任务评论表
 * </p>
 *
 * @author liujiaming
 * @since 2024-06-29
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_work_task_comment")
public class WorkTaskComment implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 评论id
     **/
    @TableId(value = "comment_id", type = IdType.AUTO)
    private Integer commentId;

    /**
     * 评论人ID
     **/
    private Long userId;

    /**
     * 内容(答案)
     **/
    private String content;

    /**
     * 新建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 主评论的id
     **/
    private Integer mainId;

    /**
     * 回复对象ID
     **/
    private Long pid;

    /**
     * 状态
     **/
    private Integer status;

    /**
     * 评论项目任务ID 或评论其他模块ID
     **/
    private Integer typeId;

    /**
     * 赞
     **/
    private Integer favour;

    /**
     * 评论分类 1：任务评论  2：日志评论
     **/
    private Integer type;


    /**
     * 评论用户
     **/
    @TableField(exist = false)
    private SimpleUser user;

    /**
     * 回复用户
     **/
    @TableField(exist = false)
    private SimpleUser replyUser;

    /**
     * 评论列表
     **/
    @TableField(exist = false)
    private List<WorkTaskComment> childCommentList;


}
