package com.liujiaming.core.feign.admin.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * @author liujiaming
 * 简单的用户对象
 */
@Data
/** 用户对象 **/
public class SimpleUser implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     **/
    private Long userId;

    /**
     * 头像
     **/
    private String img;

    /**
     * 昵称
     **/
    private String realname;

    /**
     * 部门ID
     **/
    private Integer deptId;

    /**
     * 部门名称
     **/
    private String deptName;

    public SimpleUser() {
    }

    public SimpleUser(Long userId, String img, String realname, Integer deptId, String deptName) {
        this.userId = userId;
        this.img = img;
        this.realname = realname;
        this.deptId = deptId;
        this.deptName = deptName;
    }
}
