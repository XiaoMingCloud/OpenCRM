package com.liujiaming.core.feign.hrm.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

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
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_employee")
/** HrmEmployee对象 **/
public class HrmEmployee implements Serializable {

    private static final long serialVersionUID = 1L;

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
     * 手机
     **/
    private String mobile;

    /**
     * 国家地区
     **/
    private String country;

    /**
     * 民族
     **/
    private String nation;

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
     * 籍贯
     **/
    private String nativePlace;

    /**
     * 出生日期
     **/
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date dateOfBirth;

    /**
     * 生日类型 1 阳历 2 农历
     **/
    private Integer birthdayType;

    /**
     * 生日 示例：0323
     **/
    private String birthday;

    /**
     * 年龄
     **/
    private Integer age;

    /**
     * 户籍地址
     **/
    private String address;

    /**
     * 最高学历
     **/
    private Integer highestEducation;

    /**
     * 入职时间
     **/
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date entryTime;

    /**
     * 试用期 0 无试用期
     **/
    private Integer probation;

    /**
     * 转正日期
     **/
    @JsonFormat(pattern = "yyyy-MM-dd")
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
     * 职位
     **/
    private String post;

    /**
     * 岗位职级
     **/
    private String postLevel;

    /**
     * 工作地点
     **/
    private String workAddress;

    /**
     * 工作详细地址
     **/
    private String workDetailAddress;

    /**
     * 工作城市
     **/
    private String workCity;

    /**
     * 招聘渠道
     **/
    private Integer channelId;

    /**
     * 聘用形式 1 正式 2 非正式
     **/
    private Integer employmentForms;

    /**
     * 员工状态 1正式 2试用  3实习 4兼职 5劳务 6顾问 7返聘 8外包
     **/
    private Integer status;

    /**
     * 司龄开始日期
     **/
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date companyAgeStartTime;

    /**
     * 司龄
     **/
    private Integer companyAge;

    /**
     * 候选人id
     **/
    private Integer candidateId;

    /**
     * 入职状态 1 在职 2 待入职 3 待离职 4 离职
     **/
    private Integer entryStatus;

    /**
     * 0 未删除 1 删除
     **/
    @TableLogic(value = "0", delval = "1")
    private Integer isDel;

    /**
     * 创建人id
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /**
     * 更新时间
     **/
    @TableField(fill = FieldFill.UPDATE)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateTime;

    /**
     * 部门名称
     **/
    @TableField(exist = false)
    private String deptName;


}
