package com.liujiaming.admin.entity.VO;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
 * @author liujiaming
 */
@Data
@ToString
/** 部门查询对象 **/
public class AdminDeptVO {

    /**
     * 部门ID
     **/
    private Integer deptId;

    /**
     * 部门ID2
     **/
    private Integer id;

    /**
     * 上级部门ID，0为最上级
     **/
    private Integer pid;

    /**
     * 部门名称
     **/
    private String name;

    /**
     * 部门label
     **/
    private String label;
    /**
     * 部门负责人
     **/
    private Long ownerUserId;
    /**
     * 下级部门列表
     **/
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<AdminDeptVO> children;
    /**
     * 当前部门在职人数
     **/
    private Integer currentNum;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
        this.label = name;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public Integer getDeptId() {
        return deptId;
    }

    public void setDeptId(Integer deptId) {
        this.deptId = deptId;
        this.id = deptId;
    }
}
