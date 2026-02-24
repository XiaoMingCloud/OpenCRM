package com.liujiaming.admin.entity.BO;

import lombok.Data;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 初始话用户BO
 */
@Data
public class SystemUserBO implements Serializable {

    /**
     * 用户名
     **/
    @NotNull
    private String username;

    /**
     * 凭证
     **/
    private String code;

    /**
     * 密码
     **/
    @NotNull
    private String password;
}

