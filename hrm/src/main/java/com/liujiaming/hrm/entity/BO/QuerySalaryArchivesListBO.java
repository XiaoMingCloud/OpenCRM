package com.liujiaming.hrm.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuerySalaryArchivesListBO extends PageEntity {

    /**
     * 搜索条件
     **/
    private String search;

    /**
     * 岗位
     **/
    private String post;

    /**
     * 部门id
     **/
    private Integer deptId;

    /**
     * 员工状态 1正式 2试用  3实习 4兼职 5劳务 6顾问 7返聘 8外包  11 在职 12 全职
     **/
    private Integer status;

    /**
     * 调薪状态 0 未定薪 1 已定薪 2 已调薪
     **/
    private Integer changeType;
}
