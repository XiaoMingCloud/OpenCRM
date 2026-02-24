package com.liujiaming.hrm.entity.BO;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 员工表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@Data
/** 员工添加对象 **/
public class AddEmployeeBO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 员工Id
     **/
    private Integer employeeId;

    /**
     * 员工姓名
     **/
    @NotBlank(message = "员工名称不能为空")
    private String employeeName;

    /**
     * 手机
     **/
    private String mobile;

    /**
     * 证件类型 1 身份证 2 港澳通行证 3 台湾通行证 4 护照 5 其他
     **/
    private Integer idType;

    /**
     * 证件号码
     **/
    private String idNumber;

    /**
     * 性别 1 男 2 女
     **/
    private Integer sex;

    /**
     * 邮箱
     **/
    private String email;

    /**
     * 入职时间
     **/
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    private Date entryTime;

    /**
     * 试用期 0 无试用期
     **/
    private Integer probation;

    /**
     * 转正日期
     **/
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    private Date becomeTime;

    /**
     * 工号
     **/
    private String jobNumber;

    /**
     * 部门ID
     **/
    private Integer deptId;

    /**
     * 直属上级ID
     **/
    private Integer parentId;

    /**
     * 岗位
     **/
    private String post;

    /**
     * 工作城市
     **/
    private String workCity;

    /**
     * 聘用形式 1 正式 2 非正式
     **/
    private Integer employmentForms;

    /**
     * 员工状态 1正式 2试用  3实习 4兼职 5劳务 6顾问 7返聘 8外包 9待离职 10已离职
     **/
    private Integer status;

    /**
     * 候选人id
     **/
    private Integer candidateId;

    /**
     * 入职状态 1已入职 2待入职
     **/
    private Integer entryStatus;

}
