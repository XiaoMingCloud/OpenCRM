package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 员工薪资卡信息
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_employee_salary_card")
/** HrmEmployeeSalaryCard对象 **/
public class HrmEmployeeSalaryCard implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "salary_card_id", type = IdType.AUTO)
    private Integer salaryCardId;

    private Integer employeeId;

    /**
     * 工资卡卡号
     **/
    private String salaryCardNum;

    /**
     * 开户城市
     **/
    private String accountOpeningCity;

    /**
     * 银行名称
     **/
    private String bankName;

    /**
     * 工资卡开户行
     **/
    private String openingBank;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;


}
