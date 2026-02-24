package com.liujiaming.admin.entity.BO;


import lombok.Data;
import lombok.ToString;

/**
 * @author liujiaming
 */
@Data
@ToString
/** 部门编辑对象 **/
public class AdminDeptQueryBO {

    /**
     * id
     */
    private Integer id;

    /**
     * 类型
     **/
    private String type;
}
