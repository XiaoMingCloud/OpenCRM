package com.liujiaming.authorization.entity;

import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
 * 用户状态修改
 */
@Data
@ToString
/** 用户状态修改BO **/
@Builder
public class AdminUserStatusBO {

    /**
     * ids
     **/
    private List<Long> ids;

    /**
     * 状态
     **/
    private Integer status;

}
