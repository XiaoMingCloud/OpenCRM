package com.liujiaming.admin.entity.BO;

import lombok.Data;
import lombok.ToString;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

/**
 * @author liujiaming
 * 模块设置VO
 */
@ToString
@Data
/** 应用管理设置 **/
public class ModuleSettingBO {

    /**
     * 设置ID
     **/
    @NotNull
    private Integer settingId;

    /**
     * 状态 1:启用 0:停用
     **/
    @NotNull(message = "状态不能为空")
    @Max(1)
    @Min(0)
    private Integer status;

    /**
     * 名称
     **/
    private String name;

}
