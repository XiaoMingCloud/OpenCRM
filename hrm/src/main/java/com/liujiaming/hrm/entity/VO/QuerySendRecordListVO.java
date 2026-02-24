package com.liujiaming.hrm.entity.VO;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class QuerySendRecordListVO {

    private Integer id;

    /**
     * 创建人
     **/
    private String createUserName;

    /**
     * 创建人用户id
     **/
    private Long createUserId;

    /**
     * 发放时间
     **/
    private Date createTime;

    /**
     * 薪资表总人数
     **/
    private Integer salaryNum;

    /**
     * 发放人数
     **/
    private Integer payNum;

    /**
     * 已查看人数
     **/
    private Integer readNum;

    private Integer year;

    private Integer month;
}
