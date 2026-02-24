package com.liujiaming.admin.entity.PO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 用户配置表
 * </p>
 *
 * @author liujiaming
 * @since 2024-06-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
@TableName("xiaomingcloud_admin_user_config")
/** AdminUserConfig对象 **/
public class AdminUserConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "setting_id", type = IdType.AUTO)
    private Integer settingId;

    private Long userId;

    /**
     * 状态，0:不启用 1 ： 启用
     **/
    private Integer status;

    /**
     * 设置名称
     **/
    private String name;

    /**
     * 值
     **/
    private String value;

    /**
     * 描述
     **/
    private String description;


}
