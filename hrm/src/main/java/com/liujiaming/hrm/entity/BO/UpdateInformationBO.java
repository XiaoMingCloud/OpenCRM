package com.liujiaming.hrm.entity.BO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
public class UpdateInformationBO {

    /**
     * 员工id
     **/
    private Integer employeeId;

    /**
     * 联系人id(添加修改联系人需要)
     **/
    private Integer contactsId;

    /**
     * 字段列表
     **/
    private List<InformationFieldBO> dataList;

    @Getter
    @Setter
    public static class InformationFieldBO implements Serializable {

        private static final long serialVersionUID = 1L;

        @TableId(value = "id", type = IdType.AUTO)
        private Integer id;

        private Integer fieldId;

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

        /**
         * 员工id
         **/
        private Integer employeeId;


    }
}
