package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class AddEmployeeFieldManageBO {
    /**
     * 员工工号
     **/
    private String jobNumber;
    /**
     * 候选人id
     **/
    private Integer candidateId;
    /**
     * 员工Id
     **/
    private Integer employeeId;
    /**
     * 入职状态 1 在职 2 待入职
     **/
    private Integer entryStatus;
    /**
     * 员工个人字段列表
     **/
    private List<EmployeeFieldBO> employeeFieldList;
    /**
     * 员工岗位字段列表
     **/
    private List<EmployeeFieldBO> postFieldList;

    @Getter
    @Setter
    public static class EmployeeFieldBO {
        /**
         * 主键ID
         **/
        private Integer fieldId;

        /**
         * 标签分组 * 1 员工个人信息 2 通讯信息 3 教育经历 4 工作经历 5 证书/证件 6 培训经历 7 联系人 11 岗位信息 12 离职信息 21 合同信息 31 工资卡信息 32 社保信息
         **/
        private Integer labelGroup;

        /**
         * 自定义字段英文标识
         **/
        private String fieldName;

        /**
         * 字段名称
         **/
        private String name;

        /**
         * 字段值
         **/
        private Object fieldValue;

        /**
         * 字段值描述
         **/
        private String fieldValueDesc;
        /**
         * 是否固定 1 是 0 否
         **/
        private Integer isFixed;

        /**
         * 字段类型
         **/
        private Integer type;

    }
}
