package com.liujiaming.admin.entity.VO;

import lombok.Data;
import lombok.ToString;

import java.util.Date;

/**
 * @author liujiaming
 * 查询列表
 */
@Data
@ToString
/** 用户列表查询返回 **/
public class AdminUserVO {

    /**
     * 姓名
     **/
    private String realname;

    /**
     * 用户名
     **/
    private String username;

    /**
     * 用户ID
     **/
    private Long userId;

    /**
     * 性别，0 未选择 1、男 2、女
     **/
    private Integer sex;

    /**
     * 手机号
     **/
    private String mobile;

    /**
     * 密码
     **/
    private String password;

    /**
     * 邮箱
     **/
    private String email;

    /**
     * 部门ID
     **/
    private Integer deptId;

    /**
     * 部门名称
     **/
    private String deptName;

    /**
     * 状态,0禁用,1正常,2未激活
     **/
    private Integer status;

    /**
     * 创建时间
     **/
    private Date createTime;

    /**
     * 岗位
     **/
    private String post;

    /**
     * 上级ID
     **/
    private Long parentId;

    /**
     * 上级名称
     **/
    private String parentName;

    /**
     * 角色ID
     **/
    private String roleId;

    /**
     * 角色ID
     **/
    private String roleIds;

    /**
     * 角色名称
     **/
    private String roleName;

    /**
     * 用户头像
     **/
    private String img;

    /**
     * 是否超级管理员
     **/
    private Boolean isAdmin;

    private Integer isReadNotice;

    private Integer emailId;

    /**
     * 用户标识,0 主账号 1 部门负责人 2 普通用户
     **/
    private Integer userIdentity = 2;

    private Integer hisTable;
}
