package com.liujiaming.hrm.entity.VO;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class ChangeSalaryRecordDetailVO extends SalaryRecordHeadVO {

    private Integer id;

    /**
     * 员工id
     **/
    private Integer employeeId;

    /**
     * 试用期工资
     **/
    private ChangeSalaryRecordVO proSalary;

    /**
     * 试用期调整前工资
     **/
    private String proBeforeSum;

    /**
     * 试用期调整后工资
     **/
    private String proAfterSum;

    /**
     * 转正后工资
     **/
    private ChangeSalaryRecordVO salary;

    /**
     * 正式调整前工资
     **/
    private String beforeSum;

    /**
     * 正式调整后工资
     **/
    private String afterSum;

    /**
     * 备注
     **/
    private String remarks;

    /**
     * 生效时间
     **/
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date enableDate;

    /**
     * 状态 0 未生效 1 已生效 2 已取消
     **/
    private Integer status;

    /**
     * 调薪原因 0 入职定薪 1 入职核定 2 转正 3 晋升 4 调动 5 年中调薪 6 年度调薪 7 特别调薪 8 其他
     **/
    private Integer changeReason;

    /**
     * 是否可以更新
     **/
    private Boolean isUpdate;

    /**
     * 是否可以取消
     **/
    private Boolean isCancel;

    /**
     * 是否可以删除
     **/
    private Boolean isDelete;


}
