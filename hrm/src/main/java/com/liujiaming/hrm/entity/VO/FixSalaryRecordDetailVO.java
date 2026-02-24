package com.liujiaming.hrm.entity.VO;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class FixSalaryRecordDetailVO extends SalaryRecordHeadVO {

    private Integer id;

    /**
     * 状态 0 未生效 1 已生效 2 已取消
     **/
    private Integer status;

    /**
     * 备注
     **/
    private String remarks;

    /**
     * 调薪原因 0 入职定薪 1 入职核定 2 转正 3 晋升 4 调动 5 年中调薪 6 年度调薪 7 特别调薪 8 其他
     **/
    private Integer changeReason;

    /**
     * 试用期工资
     **/
    private List<ChangeSalaryOptionVO> proSalary;

    /**
     * 转正后工资
     **/
    private List<ChangeSalaryOptionVO> salary;

    /**
     * 试用期总计
     **/
    private String proSum;

    /**
     * 转正后总计
     **/
    private String sum;

    /**
     * 是否可以更新
     **/
    private Boolean isUpdate;


}
