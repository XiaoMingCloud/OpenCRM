package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 *
 * </p>
 *
 * @author liujiaming
 * @since 2024-11-06
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_salary_archives_option")
/** HrmSalaryArchivesOption对象 **/
public class HrmSalaryArchivesOption implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 员工id
     **/
    private Integer employeeId;

    private Integer isPro;

    /**
     * 薪资项code
     **/
    private Integer code;

    /**
     * 薪资项名称
     **/
    private String name;

    /**
     * 薪资
     **/
    private String value;


}
