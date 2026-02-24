package com.liujiaming.admin.entity.VO;

import lombok.Data;
import lombok.ToString;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 语言包表
 * </p>
 *
 * @author liujiaming
 * @since 2024-12-02
 */
@Data
@ToString
/** 语言包列表查询返回 **/
public class AdminLanguagePackVO implements Serializable {


    /**
     * 语言包id
     **/
    private Integer languagePackId;

    /**
     * 语言包名称
     **/
    private String languagePackName;

    /**
     * 创建人ID
     **/
    private Long createUserId;

    /**
     * 创建时间
     **/
    private Date createTime;

    /**
     * 更新时间
     **/
    private Date updateTime;

    /**
     * 默认语言，0，否，1，是
     **/
    private Integer defaultLanguage = 0;
}
