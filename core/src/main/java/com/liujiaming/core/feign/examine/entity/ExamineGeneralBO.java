package com.liujiaming.core.feign.examine.entity;

import lombok.Data;

import java.util.List;

/**
 * @author liujiaming
 * @date 2024/12/17
 */
@Data
public class ExamineGeneralBO {

    /**
     * 流程ID
     **/
    private Integer flowId;

    /**
     * 用户列表
     **/
    private List<Long> userList;

    /**
     * 部门列表
     **/
    private List<Integer> deptList;

    /**
     * 角色列表
     **/
    private List<Integer> roleList;
}
