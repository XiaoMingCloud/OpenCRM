package com.liujiaming.core.common.log;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.util.Date;

@Data
public class SysLogEntity {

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

    private Long userId;

    /**
     * 操作人名称
     **/
    private String realname;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

}
