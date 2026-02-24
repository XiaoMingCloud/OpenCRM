package com.liujiaming.admin.entity.BO;

import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
 * @author zhangzhiwe
 * 用户状态修改
 */
@Data
@ToString
/** 用户状态修改BO **/
public class AdminUserStatusBO {

    /**
     * ids
     **/
    private List<Long> ids;

    /**
     * 状态
     **/
    private Integer status;

    /**
     * 密码
     **/
    private String password;

}
