package com.liujiaming.admin.entity.VO;

import com.liujiaming.admin.entity.PO.AdminRole;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
 * @author liujiaming
 * 查询角色功能
 */
@Data
@ToString
/** 查询角色功能 **/
public class AdminRoleVO {

    /**
     * 父级id
     **/
    private Integer pid;

    /**
     * 名称
     **/
    private String name;

    /**
     * 角色列表
     **/
    private List<AdminRole> list;
}
