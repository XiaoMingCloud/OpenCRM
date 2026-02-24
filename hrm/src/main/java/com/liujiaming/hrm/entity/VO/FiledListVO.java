package com.liujiaming.hrm.entity.VO;

import lombok.Data;

import java.util.Date;

@Data
public class FiledListVO {
    /**
     * 标签 1 个人信息 2 通讯信息 7 联系人信息 11 岗位信息
     **/
    private Integer labelGroup;
    /**
     * 修改时间
     **/
    private Date updateTime;
    /**
     * 名称
     **/
    private String name;
}
