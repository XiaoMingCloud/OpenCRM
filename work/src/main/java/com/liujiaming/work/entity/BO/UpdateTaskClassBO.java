package com.liujiaming.work.entity.BO;

import lombok.Data;

import java.util.List;

/**
 * @author liujiaming
 */

/**
 * 移动项目任务更新信息
 **/
@Data

public class UpdateTaskClassBO {
    /**
     * 原列表id
     **/
    private Integer fromId;

    /**
     * 原列表任务id
     **/
    private List<Integer> fromList;

    /**
     * 新列表id
     **/
    private Integer toId;

    /**
     * 新列表任务id
     **/
    private List<Integer> toList;
}
