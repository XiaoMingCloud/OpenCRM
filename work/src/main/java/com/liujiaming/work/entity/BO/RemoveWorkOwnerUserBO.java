package com.liujiaming.work.entity.BO;

import lombok.Data;

/**
 * @author liujiaming
 */
@Data
public class RemoveWorkOwnerUserBO {
    /**
     * 项目id
     **/
    private Integer workId;

    /**
     * 员工id
     **/
    private Long ownerUserId;
}
