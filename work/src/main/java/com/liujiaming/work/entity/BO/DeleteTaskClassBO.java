package com.liujiaming.work.entity.BO;

import lombok.Data;

import javax.validation.constraints.NotNull;
/**
 * 删除任务列表参数
 **/

/**
 * @author liujiaming
 */
@Data

public class DeleteTaskClassBO {
    /**
     * 项目id
     **/
    @NotNull
    private Integer workId;

    /**
     * 列表id
     **/
    @NotNull
    private Integer classId;
}
