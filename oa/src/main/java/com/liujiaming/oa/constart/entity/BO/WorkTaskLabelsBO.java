package com.liujiaming.oa.constart.entity.BO;

import lombok.Data;

/**
 * @author liujiaming
 */
@Data
/** 任务设置标签参数 **/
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
