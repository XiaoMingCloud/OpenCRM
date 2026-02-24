package com.liujiaming.hrm.entity.BO;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QueryDeptListBO {

    /**
     * 部门名称
     **/
    private String name;

    /**
     * 类型 tree 树结构 update 编辑
     **/
    private String type;

    
    private Integer id;
}
