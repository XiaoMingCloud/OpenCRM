package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QueryRecordListBO {

    /**
     * 操作类型 1 员工  2 招聘管理 3 候选人 4 绩效管理
     **/
    private Integer type;

    /**
     * 操作对象id
     **/
    private Integer typeId;
}
