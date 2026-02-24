package com.liujiaming.core.feign.crm.entity;

import lombok.Data;

import java.util.List;

/**
 * 当前用户可查询对象
 *
 * @author liujiaming
 */

/**
 * 用户可查询对象
 **/
@Data
public class BiAuthority {

    /**
     * 用户列表
     **/
    private List<Long> userIds;

    /**
     * 部门列表
     **/
    private List<Integer> deptIds;
}
