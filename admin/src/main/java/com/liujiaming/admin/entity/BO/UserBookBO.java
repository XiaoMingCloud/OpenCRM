package com.liujiaming.admin.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Data;

/**
 * @author liujiaming
 */
@Data
/** 通讯录查询 **/
public class UserBookBO extends PageEntity {

    /**
     * 搜索关键字
     **/
    private String search;

    /**
     * 排列顺序 2倒序 其他是正序
     **/
    private Integer initial;

    /**
     * 部门id
     **/
    private Integer deptId;

    /**
     * 关注状态,0未关注,1已关注
     **/
    private Integer status;

    /**
     * 用户ID
     **/
    private Long userId;

}
