package com.liujiaming.core.feign.admin.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 系统登录日志表
 * </p>
 *
 * @author liujiaming
 * @since 2024-06-03
 */
@Data
public class LoginLogEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 操作人id
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long userId;

    /**
     * 操作人
     **/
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
