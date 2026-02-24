package com.liujiaming.work.entity.BO;

import com.liujiaming.work.entity.PO.WorkUser;
import lombok.Data;

import java.util.List;

/**
 * @author liujiaming
 */

/**
 * 设置项目成员角色参数
 **/
@Data

public class SetWorkOwnerRoleBO {
    /**
     * 项目id
     **/
    private Integer workId;

    /**
     * 成员角色列表
     **/
    private List<WorkUser> list;
}
