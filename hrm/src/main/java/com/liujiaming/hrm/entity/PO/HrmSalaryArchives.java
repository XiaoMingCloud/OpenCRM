package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 薪资档案表
 * </p>
 *
 * @author liujiaming
 * @since 2024-11-05
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_salary_archives")
/** HrmSalaryArchives对象 **/
public class HrmSalaryArchives implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 调薪原因 1 入职核定 2 转正 3 晋升 4 调动 5 年中调薪 6 年度调薪 7 特别调薪 8 其他
     **/
    private Integer changeReason;

    /**
     * 最近调整日期
     **/
    private Date changeData;

    /**
     * 员工id
     **/
    private Integer employeeId;

    /**
     * 调薪状态 0 未定薪 1 已定薪 2 已调薪
     **/
    private Integer changeType;

    /**
     * 备注
     **/
    private String remarks;


}
