package com.liujiaming.work.entity.BO;

import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author liujiaming
 */

/**
 * 移动工作台任务更新信息
 **/
@Data

public class UpdateTaskTopBo {
    /**
     * 原列表id
     **/
    @NotNull
    private Integer fromTopId;

    /**
     * 原列表任务id
     **/
    private List<Integer> fromList;

    /**
     * 新列表id
     **/
    @NotNull
    private Integer toTopId;

    /**
     * 新列表任务id
     **/
    private List<Integer> toList;
}
