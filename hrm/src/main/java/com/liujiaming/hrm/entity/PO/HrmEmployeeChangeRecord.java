package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 员工岗位/职位变更记录表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_employee_change_record")
/** HrmEmployeeChangeRecord对象 **/
public class HrmEmployeeChangeRecord implements Serializable {

    private static final long serialVersionUID = 1L;
    //记录id
    @TableId(value = "record_id", type = IdType.AUTO)
    private Integer recordId;

    /**
     * 员工id
     **/
    private Integer employeeId;

    /**
     * 变动类型 4 转正 5调岗 6晋升 7降级 8转为全职员工
     **/
    private Integer changeType;

    /**
     * 异动原因 1 组织架构调整 2个人申请 3 工作安排 4 违规违纪 5 绩效不达标 6 个人身体原因 7 不适应当前岗位
     **/
    private Integer changeReason;

    /**
     * 原部门
     **/
    private Integer oldDept;

    /**
     * 新部门
     **/
    private Integer newDept;

    /**
     * 原岗位
     **/
    private String oldPost = "";

    /**
     * 新岗位
     **/
    private String newPost = "";

    /**
     * 新职级
     **/
    private String oldPostLevel = "";

    /**
     * 新职级
     **/
    private String newPostLevel = "";

    /**
     * 原工作地点
     **/
    private String oldWorkAddress = "";

    /**
     * 新工作地点
     **/
    private String newWorkAddress = "";

    /**
     * 原直属上级
     **/
    private Integer oldParentId;

    /**
     * 新直属上级
     **/
    private Integer newParentId;

    /**
     * 试用期
     **/
    private Integer probation;

    /**
     * 生效时间
     **/
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    private Date effectTime;

    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 备注
     **/
    @TableField(exist = false)
    private String remarks;


}
