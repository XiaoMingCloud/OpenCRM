package com.liujiaming.work.entity.VO;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author liujiaming
 */
@Data
@Accessors(chain = true)
/** 项目任务列表统计信息 **/
public class WorkClassStatsVO {
    /**
     * 任务列表名称
     **/
    private String className;

    /**
     * 任务完成数
     **/
    private Integer complete;

    /**
     * 任务未完成数
     **/
    private Integer undone;
}
