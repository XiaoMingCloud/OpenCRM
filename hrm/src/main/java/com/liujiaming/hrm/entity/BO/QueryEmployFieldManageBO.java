package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
/** 查询员工自定义字段管理对象 **/
public class QueryEmployFieldManageBO {
    /**
     * 入职状态 1 在职 2 待入职
     **/
    private Integer entryStatus;
    /**
     * 标签 1 个人信息 2 岗位信息 3 合同 4 工资社保
     **/
    private Integer label;
}
