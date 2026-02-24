package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 系统自动生成编号设置表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-28
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_number_setting")
/** CrmNumberSetting对象 **/
public class CrmNumberSetting implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 设置id
     **/
    @TableId(value = "setting_id", type = IdType.AUTO)
    private Integer settingId;

    /**
     * 父级设置id
     **/
    private Integer pid;

    /**
     * 编号顺序
     **/
    private Integer sort;

    /**
     * 编号类型 1文本 2日期 3数字
     **/
    private Integer type;

    /**
     * 文本内容或日期格式或起始编号
     **/
    private String value;

    /**
     * 递增数
     **/
    private Integer increaseNumber;

    /**
     * 重新编号周期 1每天 2每月 3每年 4从不
     **/
    private Integer resetType;

    /**
     * 上次生成的编号
     **/
    private Integer lastNumber;

    /**
     * 上次生成的时间
     **/
    private Date lastDate;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 创建人id
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;


}
