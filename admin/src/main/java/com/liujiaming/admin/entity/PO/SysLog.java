package com.liujiaming.admin.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 系统日志
 * </p>
 *
 * @author liujiaming
 * @since 2024-11-25
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_admin_system_log")
/** SysLog对象 **/
public class SysLog implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    @JsonIgnore
    private Long id;

    /**
     * 类名
     **/
    private String className;

    /**
     * 方法名
     **/
    private String methodName;

    /**
     * 参数
     **/
    private String args;

    /**
     * 模块名称
     **/
    private String model;

    /**
     * 子模块名称（线索，客户。。。）
     **/
    private Integer subModelLabel;

    /**
     * 子模块名称（线索，客户。。。）
     **/
    private String subModel;

    /**
     * 对象
     **/
    private String object;

    /**
     * 行为
     **/
    private String behavior;

    /**
     * 操作详情
     **/
    private String detail;

    /**
     * ip地址
     **/
    private String ipAddress;

    /**
     * 操作用户ID
     **/
    private Long userId;

    /**
     * 操作人名称
     **/
    private String realname;


    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;


}
