package com.liujiaming.hrm.entity.VO;

import lombok.Data;

import java.util.Date;

@Data
public class MySurveyVO {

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
     * 入职日期
     **/
    private Date entryTime;

    /**
     * 转正日期
     **/
    private Date becomeTime;

    /**
     * 头像
     **/
    private String img;

    /**
     * 公司名称
     **/
    private String companyName;

    /**
     * 入职天数
     **/
    private Long entryDay;

    /**
     * 工资条备注
     **/
    private String slipRemarks;
}
