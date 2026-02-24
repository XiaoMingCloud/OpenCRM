package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 员工异常表动记录表（薪资列表统计需要）
 * </p>
 *
 * @author liujiaming
 * @since 2024-06-08
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_employee_abnormal_change_record")
/** HrmEmployeeAbnormalChangeRecord对象 **/
public class HrmEmployeeAbnormalChangeRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "change_record_id", type = IdType.AUTO)
    private Integer changeRecordId;

    /**
     * 异动类型 1 新入职 2 离职 3 转正 4 调岗
     **/
    private Integer type;

    /**
     * 异动员工id
     **/
    private Integer employeeId;

    /**
     * 异动时间
     **/
    private Date changeTime;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;


}
