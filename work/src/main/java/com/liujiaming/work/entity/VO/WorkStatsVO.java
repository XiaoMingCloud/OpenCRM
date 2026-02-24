package com.liujiaming.work.entity.VO;

import com.liujiaming.core.feign.admin.entity.SimpleUser;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author liujiaming
 */
@Data
@Accessors(chain = true)
/** 项目统计 **/
public class WorkStatsVO {
    /**
     * 项目任务列表统计
     **/
    private List<WorkClassStatsVO> classStatistics;

    /**
     * 项目任务标签统计
     **/
    private List<WorkLabelStatsVO> labelStatistics;

    /**
     * 项目成员任务统计
     **/
    private List<WorkUserStatsVO> memberTaskStatistics;

    /**
     * 项目负责人
     **/
    private List<SimpleUser> ownerList;

    /**
     * 项目任务统计
     **/
    private WorkTaskStatsVO taskStatistics;

    /**
     * 项目成员
     **/
    private List<SimpleUser> userList;
}
