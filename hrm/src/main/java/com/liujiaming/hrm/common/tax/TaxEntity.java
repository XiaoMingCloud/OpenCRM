package com.liujiaming.hrm.common.tax;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class TaxEntity {
    /**
     * 税率
     **/
    private Integer taxRate;

    /**
     * 速算扣除数
     **/
    private Integer quickDeduction;
}
