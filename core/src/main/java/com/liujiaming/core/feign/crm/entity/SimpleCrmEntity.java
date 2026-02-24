package com.liujiaming.core.feign.crm.entity;

import lombok.Data;

import java.io.Serializable;

@Data
/** crm模板 **/
public class SimpleCrmEntity implements Serializable {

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
