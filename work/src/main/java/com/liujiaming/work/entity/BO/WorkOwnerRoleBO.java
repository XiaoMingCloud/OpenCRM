package com.liujiaming.work.entity.BO;

import lombok.Data;

/**
 * @author liujiaming
 */

/**
 * 项目成员角色信息
 **/
@Data
public class WorkOwnerRoleBO {
    /**
     * 成员id
     **/
    private Long userId;

    /**
     * 成员姓名
     **/
    private String realname;

    /**
     * 成员头像
     **/
    private String img;

    /**
     * 角色id
     **/
    private Integer roleId;

    /**
     * 角色名称
     **/
    private String roleName;
}
