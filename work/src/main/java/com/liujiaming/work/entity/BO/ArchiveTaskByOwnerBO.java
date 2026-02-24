package com.liujiaming.work.entity.BO;

import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author liujiaming
 */
@Data
/** 归档已完成任务参数 **/
public class ArchiveTaskByOwnerBO {
    /**
     * 项目id
     **/
    @NotNull
    private Integer workId;

    /**
     * 负责人id
     **/
    @NotNull
    private Long userId;
}
