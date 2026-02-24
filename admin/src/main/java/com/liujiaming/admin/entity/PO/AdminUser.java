package com.liujiaming.admin.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 用户表
 * </p>
 *
 * @author liujiaming
 * @since 2024-06-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_admin_user")
/** AdminUser对象 **/
public class AdminUser implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     **/
    @TableId(value = "user_id", type = IdType.AUTO)
    private Long userId;

    /**
     * 用户名
     **/
    private String username;

    /**
     * 密码
     **/
    private String password;

    /**
     * 安全符
     **/
    private String salt;

    /**
     * 头像
     **/
    private String img;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 真实姓名
     **/
    private String realname;

    /**
     * 员工编号
     **/
    private String num;

    /**
     * 手机号
     **/
    private String mobile;

    /**
     * 邮箱
     **/
    private String email;

    /**
     * 0 未选择 1 男 2 女
     **/
    private Integer sex;

    /**
     * 部门
     **/
    private Integer deptId;

    /**
     * 部门名称
     **/
    @TableField(exist = false)
    private String deptName;

    /**
     * 岗位
     **/
    private String post;

    /**
     * 状态,0禁用,1正常,2未激活
     **/
    private Integer status;

    /**
     * 直属上级ID
     **/
    private Long parentId;

    /**
     * 最后登录时间
     **/
    private Date lastLoginTime;

    /**
     * 最后登录IP 注意兼容IPV6
     **/
    private String lastLoginIp;


    @TableField(exist = false)
    private String companyName;

    /**
     * 是否删除 0 未删除 1 已删除
     **/
    private Integer isDel;


}
