package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 场景默认关系表
 * </p>
 *
 * @author liujiaming
 * @since 2024-06-06
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_scene_default")
/** CrmSceneDefault对象 **/
public class CrmSceneDefault implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "default_id", type = IdType.AUTO)
    private Integer defaultId;

    /**
     * 类型
     **/
    private Integer type;

    /**
     * 人员ID
     **/
    private Long userId;

    /**
     * 场景ID
     **/
    private Integer sceneId;


}
