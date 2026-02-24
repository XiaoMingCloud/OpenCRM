package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 打卡记录表
 * </p>
 *
 * @author liujiaming
 * @since 2024-12-07
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_attendance_clock")
/** HrmAttendanceClock对象 **/
public class HrmAttendanceClock implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 打卡记录id
     **/
    @TableId(value = "clock_id", type = IdType.AUTO)
    private Integer clockId;

    /**
     * 打卡人
     **/
    private Integer clockEmployeeId;


    /**
     * 打卡时间
     **/
    private Date clockTime;

    /**
     * 打卡类型 1 上班打卡 2 下班打卡
     **/
    private Integer clockType;

    /**
     * 上班日期
     **/
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date attendanceTime;

    /**
     * 打卡类型 1手机端打卡 2手工录入
     **/
    private Integer type;

    /**
     * 考勤地址
     **/
    private String address;

    /**
     * 精度
     **/
    private String lng;

    /**
     * 维度
     **/
    private String lat;

    /**
     * 备注
     **/
    private String remark;

    /**
     * 员工名称
     **/
    @TableField(exist = false)
    private String employeeName;


}
