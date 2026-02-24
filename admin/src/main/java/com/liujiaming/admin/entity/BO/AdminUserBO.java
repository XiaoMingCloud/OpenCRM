package com.liujiaming.admin.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

/**
 * @author zhangzhiwe
 * 用户列表业务对象
 */
@Data
@ToString
@EqualsAndHashCode(callSuper = false)
/** 用户列表查询 **/
public class AdminUserBO extends PageEntity {

    /**
     * 类型
     **/
    private Integer label;

    /**
     * 昵称
     **/
    private String realname;

    /**
     * 状态
     **/
    private Integer status;

    /**
     * 角色ID
     **/
    private Integer roleId;

    /**
     * 部门ID
     **/
    private Integer deptId;

    /**
     * 部门ID列表
     **/
    private List<Integer> deptIdList = new ArrayList<>();


    /**
     * 用户列表
     **/
    private List<Long> userIdList;


    /**
     * 部门负责人ID
     **/
    private Long deptOwnerUserId;

    /**
     * 用户ID
     **/
    private Long userId;

    /**
     * 是否展示子级部门 0不需要 1 需要
     **/
    private Integer isNeedChild;
}
