package com.liujiaming.core.feign.crm.entity;

import com.liujiaming.core.entity.PageEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * @author liujiaming
 * bi参数
 */
@EqualsAndHashCode(callSuper = true)
/** bi查询相关参数 **/
@Data
public class BiParams extends PageEntity {

    /**
     * 部门ID
     **/
    private Integer deptId;

    /**
     * 用户ID
     **/
    private Long userId;

    /**
     * 用户组ids
     **/
    private List<Long> userIds;


    /**
     * 类型 今天,昨天,本年，去年，本季等
     **/
    private String type;


    /**
     * 开始时间
     **/
    private String startTime;

    /**
     * 结束时间
     **/
    private String endTime;

    /**
     * 0 部门 1员工
     **/
    private Integer isUser = 1;

    /**
     * 类型ID
     **/
    private Integer typeId;

    /**
     * 年份
     **/
    private Integer year;

    /**
     * 菜单ID
     **/
    private Integer menuId;

    /**
     * 月份
     **/
    private Integer moneyType;

    /**
     * 数据类型
     **/
    private Integer dataType;

    /**
     * 查询类型，跟进记录需要
     **/
    private Integer queryType;

    /**
     * crm类型
     **/
    private Integer label;


    /**
     * 排序方式
     **/
    private Integer order;

    /**
     * 排序字段
     **/
    private String sortField;

    /**
     * 检查状态
     **/
    private Integer checkStatus;

    /**
     * 子用户
     **/
    private Integer subUser;

    /**
     * 搜索关键字
     **/
    private String search;

    private Integer day;
}
