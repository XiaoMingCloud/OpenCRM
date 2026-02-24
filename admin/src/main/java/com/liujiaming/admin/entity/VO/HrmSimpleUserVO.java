package com.liujiaming.admin.entity.VO;

import lombok.Data;

import java.io.Serializable;

/**
 * @author liujiaming
 * 简单的用户对象
 */
@Data
/** 用户对象 **/
public class HrmSimpleUserVO implements Serializable {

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
     * 岗位
     **/
    private String post;

    /**
     * 手机号
     **/
    private String mobile;

    /**
     * 性别
     **/
    private Integer sex;
}
