package com.liujiaming.crm.entity.VO;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
/** CrmActionRecordVO对象 **/
public class CrmActionRecordVO {
    private static final long serialVersionUID = 1L;

    private Integer id;

    /**
     * 操作人ID
     **/
    private Long createUserId;

    /**
     * 创建时间
     **/
    private Date createTime;

    /**
     * ip地址
     **/
    private String ipAddress;

    /**
     * 模块类型
     **/
    private Integer types;

    /**
     * 被操作对象ID
     **/
    private Integer actionId;

    /**
     * 对象
     **/
    private String object;

    /**
     * 行为
     **/
    private Integer behavior;

    /**
     * 内容
     **/
    private Object content;

    /**
     * 详情
     **/
    private String detail;


    /**
     * 昵称
     **/
    private String realname;

    /**
     * 头像
     **/
    private String img;
}
