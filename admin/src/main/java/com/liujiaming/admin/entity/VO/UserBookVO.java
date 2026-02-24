package com.liujiaming.admin.entity.VO;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author liujiaming
 */
@Data
public class UserBookVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 姓名
     **/
    private String realname;

    /**
     * 头像
     **/
    private String img;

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
     * 关注状态,0未关注,1已关注
     **/
    private Integer status;

    /**
     * 状态,0禁用,1正常,2未激活
     **/
    private Integer userStatus;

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
     * 角色名称
     **/
    private String roleName;

    /**
     * 首字母
     **/
    private String initial;
}
