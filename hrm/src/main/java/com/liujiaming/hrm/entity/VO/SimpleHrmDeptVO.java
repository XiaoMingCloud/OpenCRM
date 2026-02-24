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
public class SimpleHrmDeptVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 部门id
     **/
    private Integer deptId;

    /**
     * 部门姓名
     **/
    private String deptName;


}
