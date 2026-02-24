package com.liujiaming.core.feign.admin.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * @author liujiaming
 * 简单的部门对象
 */
@Data
/** 简单部门对象 **/
public class SimpleDept implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
     **/
    private Integer id;

    /**
     * 名称
     **/
    private String name;

}
