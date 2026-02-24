package com.liujiaming.hrm.entity.VO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class QueryEmployeeListByDeptIdVO {

    /**
     * 员工id
     **/
    @TableId(value = "employee_id", type = IdType.AUTO)
    private Integer employeeId;

    /**
     * 员工姓名
     **/
    private String employeeName;

    /**
     * 部门
     **/
    private String deptName;

    /**
     * 职位
     **/
    private String post;

    /**
     * 工号
     **/
    private String jobNumber;

    /**
     * 聘用形式 1 正式 2 非正式
     **/
    private Integer employmentForms;

    /**
     * 入职时间
     **/
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date entryTime;
}
