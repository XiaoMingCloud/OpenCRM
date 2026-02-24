package com.liujiaming.hrm.entity.VO;

import com.liujiaming.hrm.entity.PO.HrmSalarySlipOption;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class QuerySalarySlipListVO {

    private Integer id;

    private Integer year;

    private Integer month;

    private Integer readStatus;

    /**
     * 薪资项
     **/
    private List<HrmSalarySlipOption> salarySlipOptionList;
}
