package com.liujiaming.hrm.entity.VO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@AllArgsConstructor
public class SalaryOptionDetailVO {

    /**
     * 薪资模板项
     **/
    private List<SalaryOptionVO> templateOption;

    /**
     * 开启模板项
     **/
    private List<SalaryOptionVO> openOption;
}
