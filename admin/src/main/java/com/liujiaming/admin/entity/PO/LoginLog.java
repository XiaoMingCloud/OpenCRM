package com.liujiaming.admin.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 系统登录日志表 es里面也保存了数据
 * </p>
 *
 * @author liujiaming
 * @since 2024-06-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_admin_login_log")
/** AdminLoginLog对象 **/
public class LoginLog implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 操作人id
     **/
    @TableField(value = "create_user_id", fill = FieldFill.INSERT)
    private Long userId;

    /**
     * 操作人
     **/
    @TableField(exist = false)
    private String realname;

    /**
     * 登录时间
     **/
    private Date loginTime;

    /**
     * 登录ip地址
     **/
    private String ipAddress;

    /**
     * 登录地点
     **/
    private String loginAddress;

    /**
     * 设备类型
     **/
    private String deviceType;

    /**
     * 终端内核
     **/
    private String core;

    /**
     * 平台
     **/
    private String platform;

    /**
     * 认证结果 1成功 2失败
     **/
    private Integer authResult;

    /**
     * 失败结果
     **/
    private String failResult;


}
