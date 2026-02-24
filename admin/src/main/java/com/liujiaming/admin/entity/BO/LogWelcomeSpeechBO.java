package com.liujiaming.admin.entity.BO;

import lombok.Data;
import lombok.ToString;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * @author liujiaming
 * 模块设置VO
 */
@ToString
@Data
/** 日志欢迎语对象 **/
public class LogWelcomeSpeechBO {

    /**
     * 设置ID
     **/
    @NotNull
    private Integer settingId;

    /**
     * 日志欢迎语
     **/
    @NotNull
    @Size(max = 100)
    private String value;

}
