package com.liujiaming.hrm.entity.BO;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.liujiaming.core.entity.PageEntity;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
/** 高级筛选基础条件对象 **/
public class QueryEmployeePageListBO extends PageEntity {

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
     * 入职时间
     **/
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    private List<Date> entryTime;

    /**
     * 工号
     **/
    private String jobNumber;

    /**
     * 部门ID
     **/
    private Integer deptId;

    /**
     * 岗位
     **/
    private String post;

    /**
     * 转正日期
     **/
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    private List<Date> becomeTime;

    /**
     * 工作地点
     **/
    private String workAddress;

    /**
     * 聘用形式 1 正式 2 非正式
     **/
    private Integer employmentForms;

    /**
     * 员工状态 1正式 2试用  3实习 4兼职 5劳务 6顾问 7返聘 8外包 9待离职 10已离职 11 在职 12 全职
     **/
    private Integer status;

    /**
     * 人事概况 1 入职 2 离职 3 转正 4 调岗 5 待入职 6 待离职
     **/
    private Integer employeeSurvey;

    /**
     * 代办提醒 2 待离职 3 合同到期 4 待转正 5 待入职 6 生日
     **/
    private Integer toDoRemind;

    /**
     * 员工id(导出使用)
     **/
    private List<Integer> employeeIds;

    /**
     * 排序字段
     **/
    private String sortField;
    /**
     * 排序字段 1 倒序 2 正序
     **/
    private Integer order;


}
