package com.liujiaming.admin.entity.VO;

import lombok.Data;
import lombok.ToString;

/**
 * @author liujiaming
 * 模块设置VO
 */
@ToString
@Data
/** 应用管理设置 **/
public class ModuleSettingVO {

    /**
     * 设置ID
     **/
    private Integer settingId;

    /**
     * 模块名字
     **/
    private String module;

    /**
     * 状态 1:启用 0:停用
     **/
    private Integer status;

    /**
     * 类型 1:普通应用 2:增值应用 3:未发布应用
     **/
    private String type;

    /**
     * 名称
     **/
    private String name;
}
