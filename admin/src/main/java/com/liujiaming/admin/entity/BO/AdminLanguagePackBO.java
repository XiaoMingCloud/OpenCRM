package com.liujiaming.admin.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liujiaming
 * 语言包服务
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString
public class AdminLanguagePackBO extends PageEntity {

    /**
     * 语言包ID
     **/
    private Integer languagePackId;

    /**
     * 语言包名称
     **/
    private String languagePackName;

}
