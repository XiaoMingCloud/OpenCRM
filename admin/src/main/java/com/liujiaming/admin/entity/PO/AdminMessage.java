package com.liujiaming.admin.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 系统消息表
 * </p>
 *
 * @author liujiaming
 * @since 2024-06-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_admin_message")
/** AdminMessage对象 **/
public class AdminMessage implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 消息ID
     **/
    @TableId(value = "message_id", type = IdType.AUTO)
    private Long messageId;

    /**
     * 消息标题
     **/
    private String title;

    /**
     * 内容
     **/
    private String content;

    /**
     * 消息大类 1 任务 2 日志 3 oa审批 4公告 5 日程 6 crm消息
     **/
    private Integer label;

    /**
     * 消息类型 详见AdminMessageEnum
     **/
    private Integer type;

    /**
     * 关联ID
     **/
    private Integer typeId;

    /**
     * 消息创建者 0为系统
     **/
    private Long createUser;

    /**
     * 接收人
     **/
    private Long recipientUser;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 是否已读 0 未读 1 已读
     **/
    private Integer isRead;

    /**
     * 已读时间
     **/
    private Date readTime;
    /**
     * valid
     **/
    @TableField(exist = false)
    private Integer valid;

    /**
     * 昵称
     **/
    @TableField(exist = false)
    private String realname;

    public AdminMessage() {
        /* 构造message对象时，默认未读，解决批量保存错误问题 */
        this.isRead = 0;
    }
}
