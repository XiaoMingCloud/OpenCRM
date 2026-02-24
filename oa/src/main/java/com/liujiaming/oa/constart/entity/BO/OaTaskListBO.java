package com.liujiaming.oa.constart.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * @author liujiaming
 */
@EqualsAndHashCode(callSuper = true)
@Data
/** 查询办公任务列表参数 **/
public class OaTaskListBO extends PageEntity {

    /**
     * 用户范围 0全部1.我负责的2.我创建的3.我参与的
     **/
    private Integer type;

    /**
     * 状态 1正在进行 5结束
     **/
    private Integer status;

    /**
     * 优先级 3高 2中 1低 0无 null全部
     **/
    private Integer priority;

    /**
     * 截止日期
     **/
    private String dueDate;

    /**
     * 为空查询我的任务 1.为下属任务 其他为指定人任务
     **/
    private Integer mold;

    /**
     * 指定人id
     **/
    private Long userId;

    /**
     * 负责人id
     **/
    private Long mainUserId;

    /**
     * 负责人ids
     **/
    private List<Long> mainUserIds;

    /**
     * 任务名称关键字
     **/
    private String search;

    /**
     * 是否导出
     **/
    private Boolean isExport;
}
