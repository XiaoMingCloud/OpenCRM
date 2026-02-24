package com.liujiaming.oa.constart.entity.BO;

import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author liujiaming
 */
@Data
/** 删除任务列表参数 **/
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
