package com.liujiaming.work.entity.BO;

import lombok.Data;

import java.util.List;

/**
 * @author liujiaming
 */

/**
 * 移动任务列表参数
 **/
@Data
public class UpdateClassOrderBO {
    /**
     * 项目成员
     **/
    private Integer workId;

    /**
     * 任务列表id数组
     **/
    private List<Integer> classIds;
}
