package com.liujiaming.hrm.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QueryInsuranceRecordListBO extends PageEntity {
    /**
     * 年份
     **/
    private Integer year;
}
