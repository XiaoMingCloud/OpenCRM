package com.liujiaming.hrm.entity.VO;

import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * 员工表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@Data
public class SimpleHrmEmployeeVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 员工id
     **/
    private Integer employeeId;

    /**
     * 员工姓名
     **/
    private String employeeName;

    /**
     * 部门名称
     **/
    private String deptName;

    /**
     * 岗位
     **/
    private String post;

    private String mobile;

    private String email;

    private Integer sex;

    /**
     * 1 在职 2 离职 3 删除
     **/
    private Integer status;

    private Integer isDel;


}
