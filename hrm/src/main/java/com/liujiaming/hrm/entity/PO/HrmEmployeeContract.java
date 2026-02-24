package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 员工合同
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_employee_contract")
/** HrmEmployeeContract对象 **/
public class HrmEmployeeContract implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "contract_id", type = IdType.AUTO)
    private Integer contractId;

    /**
     * 员工id
     **/
    private Integer employeeId;

    /**
     * 合同编号
     **/
    private String contractNum;

    /**
     * 1、固定期限劳动合同 2、无固定期限劳动合同 3、已完成一定工作任务为期限的劳动合同 4、实习协议 5、劳务合同 6、返聘协议 7、劳务派遣合同 8、借调合同 9、其他
     **/
    private Integer contractType;

    /**
     * 合同开始时间
     **/
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    private Date startTime;

    /**
     * 合同结束日期
     **/
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    private Date endTime;

    /**
     * 期限
     **/
    private Integer term;

    /**
     * 合同状态  0未执行 1 执行中、 2已到期、
     **/
    private Integer status;

    /**
     * 签约公司
     **/
    private String signCompany;

    /**
     * 合同签订日期
     **/
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    private Date signTime;

    /**
     * 备注
     **/
    private String remarks;

    /**
     * 是否到期提醒 0 否 1 是
     **/
    private Integer isExpireRemind;

    /**
     * 排序
     **/
    private Integer sort;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    private String batchId;


}
