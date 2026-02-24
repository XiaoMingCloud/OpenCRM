package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.liujiaming.core.common.RangeValidated;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 员工证书
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_employee_certificate")
/** HrmEmployeeCertificate对象 **/
@RangeValidated
public class HrmEmployeeCertificate implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "certificate_id", type = IdType.AUTO)
    private Long certificateId;

    /**
     * 员工id
     **/
    private Integer employeeId;

    /**
     * 证书名称
     **/
    private String certificateName;

    /**
     * 证书级别
     **/
    private String certificateLevel;

    /**
     * 证书编号
     **/
    private String certificateNum;

    /**
     * 有效起始日期
     **/
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    private Date startTime;

    /**
     * 有效结束日期
     **/
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    private Date endTime;

    /**
     * 发证机构
     **/
    private String issuingAuthority;

    /**
     * 发证日期
     **/
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    private Date issuingTime;

    /**
     * 备注
     **/
    private String remarks;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    private Integer sort;


}
