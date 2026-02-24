package com.liujiaming.hrm.entity.VO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuerySendDetailListVO {

    private Integer id;

    /**
     * 员工名称
     **/
    private String employeeName;

    /**
     * 工号
     **/
    private String jobNumber;

    /**
     * 部门名称
     **/
    private String deptName;

    /**
     * 岗位
     **/
    private String post;

    /**
     * 手机号
     **/
    private String mobile;

    /**
     * 查看状态 0 未查看 1 已查看
     **/
    private Integer readStatus;

    /**
     * 备注
     **/
    private String remarks;
}
