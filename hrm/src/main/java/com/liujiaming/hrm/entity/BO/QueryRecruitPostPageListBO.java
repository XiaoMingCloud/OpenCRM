package com.liujiaming.hrm.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QueryRecruitPostPageListBO extends PageEntity {

    /**
     * 职位名称
     **/
    private String postName;

    /**
     * 招聘状态 0 停止招聘 1 招聘中
     **/
    private Integer status;

    /**
     * 工作城市
     **/
    private String city;

    /**
     * 用人部门
     **/
    private Integer deptId;

    /**
     * 负责人
     **/
    private Integer ownerEmployeeId;

    /**
     * 工作性质  1 全职 2实习 3兼职 4劳务派遣 5劳务 6派遣 7外包
     **/
    private Integer jobNature;


}
