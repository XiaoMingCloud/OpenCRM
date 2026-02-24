package com.liujiaming.admin.entity.BO;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class HrmAddUserBO {

    /**
     * 密码
     **/
    private String password;

    /**
     * 部门ID
     **/
    private Integer deptId;

    /**
     * 角色id
     **/
    private String roleId;

    /**
     * 上级ID
     **/
    private Long parentId;

    /**
     * 员工id
     **/
    private List<Integer> employeeIds;


}
