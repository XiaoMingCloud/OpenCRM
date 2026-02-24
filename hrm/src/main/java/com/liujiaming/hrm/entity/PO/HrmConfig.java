package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 人力资源配置表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-13
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_config")
/** HrmConfig对象 **/
public class HrmConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "config_id", type = IdType.AUTO)
    private Integer configId;

    /**
     * 配置类型 1 淘汰原因
     **/
    private Integer type;

    /**
     * 值
     **/
    private String value;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;


}
