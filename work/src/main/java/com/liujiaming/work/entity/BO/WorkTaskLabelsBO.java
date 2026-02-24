package com.liujiaming.work.entity.BO;

import lombok.Data;

/**
 * @author liujiaming
 */

/**
 * 任务设置标签参数
 **/
@Data
public class WorkTaskLabelsBO {

    /**
     * 任务id
     **/
    private Integer taskId;

    /**
     * 标签
     **/
    private String labelId;
}
