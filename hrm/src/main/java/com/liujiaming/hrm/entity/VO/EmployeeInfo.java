package com.liujiaming.hrm.entity.VO;

import com.liujiaming.core.feign.admin.entity.AdminRole;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeInfo {


    private Integer employeeId;

    /**
     * 员工姓名
     **/
    private String employeeName;

    /**
     * 手机
     **/
    private String mobile;

    /**
     * 性别 1 男 2 女
     **/
    private Integer sex;

    /**
     * 年龄
     **/
    private Integer age;

    /**
     * 工号
     **/
    private String jobNumber;

    /**
     * 部门ID
     **/
    private Integer deptId;

    /**
     * 部门
     **/
    private String deptName;

    /**
     * 直属上级ID
     **/
    private Integer parentId;

    /**
     * 直属上级
     **/
    private Integer parentName;

    /**
     * 职位
     **/
    private String post;

    /**
     * 人资角色(如果为null只展示员工端,不为null去label字段选择展示管理或中层领导页面)
     **/
    private AdminRole role;
}
