package com.liujiaming.admin.entity.BO;

import lombok.Data;

import java.util.List;

/**
 * @author liujiaming
 * @date 2024/11/21
 */
@Data
public class AdminRoleBO {

    /**
     * 人员id列表
     **/
    private List<Long> userIds;

    /**
     * 部门id列表
     **/
    private List<Integer> deptIds;

    /**
     * 权限id列表
     **/
    private List<Integer> roleIds;

}
