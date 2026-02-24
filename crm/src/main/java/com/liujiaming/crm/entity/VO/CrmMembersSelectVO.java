package com.liujiaming.crm.entity.VO;

import lombok.Data;
import lombok.ToString;

/**
 * 团队成员查询VO
 *
 * @author liujiaming
 */
@Data
@ToString
/** 团队成员查询VO **/
public class CrmMembersSelectVO {

    /**
     * 用户ID
     **/
    private Long userId;

    /**
     * 昵称
     **/
    private String realname;

    /**
     * 部门名称
     **/
    private String deptName;

    /**
     * 权限
     **/
    private Integer power;

    /**
     * 过期时间
     **/
    private String expiresTime;
}
