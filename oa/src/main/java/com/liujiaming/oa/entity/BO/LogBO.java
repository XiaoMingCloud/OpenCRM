package com.liujiaming.oa.entity.BO;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.liujiaming.core.entity.PageEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
/** 日志搜索BO **/
public class LogBO extends PageEntity {

    /**
     * 类型
     **/
    private Integer by;

    /**
     * 日期类型
     **/
    private String type;

    private Integer completeType;

    /**
     * 创建人ID
     **/
    private String createUserId;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date startTime;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date endTime;

    /**
     * 部门列表
     **/
    private List<Integer> deptIds;

    private Integer categoryId;

    private Integer crmType;
    private Integer order;
    private Integer today;
    private String search;
    private String sortField;
    private Integer logId;
}
