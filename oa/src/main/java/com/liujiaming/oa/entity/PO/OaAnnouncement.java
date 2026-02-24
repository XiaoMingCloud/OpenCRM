package com.liujiaming.oa.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import com.liujiaming.core.feign.admin.entity.SimpleDept;
import com.liujiaming.core.feign.admin.entity.SimpleUser;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 公告表
 * </p>
 *
 * @author liujiaming
 * @since 2024-07-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_oa_announcement")
/** OaAnnouncement对象 **/
public class OaAnnouncement implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "announcement_id", type = IdType.AUTO)
    private Integer announcementId;

    /**
     * 标题
     **/
    private String title;

    /**
     * 内容
     **/
    private String content;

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
     * 开始时间
     **/
    private Date startTime;

    /**
     * 结束时间
     **/
    private Date endTime;

    /**
     * 通知部门
     **/
    private String deptIds;

    /**
     * 通知人
     **/
    private String ownerUserIds;

    /**
     * 已读用户
     **/
    private String readUserIds;


    /**
     * 用户Id
     **/
    @TableField(exist = false)
    private Long userId;

    /**
     * 用户名
     **/
    @TableField(exist = false)
    private String username;

    /**
     * 用户头像
     **/
    @TableField(exist = false)
    private String img;

    /**
     * 用户昵称
     **/
    @TableField(exist = false)
    private String realname;

    /**
     * 父级ID
     **/
    @TableField(exist = false)
    private Long parentId;

    /**
     * 是否已读
     **/
    @TableField(exist = false)
    private Integer isRead;

    /**
     * 通知部门
     **/
    @TableField(exist = false)
    private List<SimpleDept> deptList;

    /**
     * 通知人
     **/
    @TableField(exist = false)
    private List<SimpleUser> ownerUserList;

}
