package com.liujiaming.hrm.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuerySendDetailListBO extends PageEntity {

    private Integer id;

    private String search;

    /**
     * 查看状态 0 未查看 1 已查看
     **/
    private Integer readStatus;

    /**
     * 备注
     **/
    private String remarks;

    /**
     * 备注
     **/
    private Integer deptId;
}
