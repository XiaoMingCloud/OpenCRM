package com.liujiaming.admin.entity.PO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Objects;

/**
 * <p>
 * 后台菜单表
 * </p>
 *
 * @author liujiaming
 * @since 2024-06-03
 */
@Data
@Accessors(chain = true)
@TableName("xiaomingcloud_admin_menu")
/** AdminMenu对象 **/
public class AdminMenu implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 菜单ID
     **/
    @TableId(value = "menu_id", type = IdType.AUTO)
    private Integer menuId;

    /**
     * 上级菜单ID
     **/
    private Integer parentId;

    /**
     * 菜单名称
     **/
    private String menuName;

    /**
     * 权限标识
     **/
    private String realm;

    /**
     * 权限URL
     **/
    private String realmUrl;

    /**
     * 所属模块
     **/
    private String realmModule;

    /**
     * 菜单类型  1目录 2 菜单 3 按钮 4特殊
     **/
    private Integer menuType;

    /**
     * 排序（同级有效）
     **/
    private Integer sort;

    /**
     * 状态 1 启用 0 禁用
     **/
    private Integer status;

    /**
     * 菜单说明
     **/
    private String remarks;

    @TableField(exist = false)
    /** 数据权限 **/
    private Integer dataType;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AdminMenu adminMenu = (AdminMenu) o;
        return Objects.equals(menuId, adminMenu.menuId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(menuId);
    }
}
