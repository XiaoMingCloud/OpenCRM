package com.liujiaming.admin.entity.BO;

import lombok.Data;

import java.util.List;

/**
 * @author liujiaming
 * @date 2024/11/17
 */
@Data
public class AdminInitDataBO {

    /**
     * 密码
     **/
    private String password;

    /**
     * 临时码
     **/
    private String temporaryCode;

    /**
     * 模块
     **/
    private List<String> modules;

}
