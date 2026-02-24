package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 场景
 * </p>
 *
 * @author liujiaming
 * @since 2024-06-06
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_scene")
/** CrmScene对象 **/
public class CrmScene implements Serializable {

    private static final long serialVersionUID = 1L;
    @TableId(value = "scene_id", type = IdType.AUTO)
    private Integer sceneId;
    /**
     * 分类
     **/
    @NotNull
    private Integer type;
    /**
     * 场景名称
     **/
    @NotNull
    private String name;
    /**
     * 用户ID
     **/
    private Long userId;
    /**
     * 排序ID
     **/
    private Integer sort;
    /**
     * 属性值
     **/
    @NotNull
    private String data;
    /**
     * 1隐藏
     **/
    private Integer isHide;
    /**
     * 1系统0自定义
     **/
    private Integer isSystem;
    /**
     * 系统参数
     **/
    private String bydata;
    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;
    /**
     * 更新时间
     **/
    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;
    /**
     * 是否默认
     **/
    @TableField(exist = false)
    private Integer isDefault;

    public CrmScene() {
    }


    public CrmScene(Integer type, String name, Long userId, Integer sort, String data, Integer isHide, Integer isSystem, String bydata) {
        this.type = type;
        this.name = name;
        this.userId = userId;
        this.sort = sort;
        this.data = data;
        this.isHide = isHide;
        this.isSystem = isSystem;
        this.bydata = bydata;
    }


}
