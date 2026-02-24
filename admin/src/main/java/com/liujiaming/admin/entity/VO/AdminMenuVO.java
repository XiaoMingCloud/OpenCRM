package com.liujiaming.admin.entity.VO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
 * @author liujiaming
 * 菜单相关VO
 */
@Data
@ToString
/** 角色列表返回 **/
public class AdminMenuVO {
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
     * 菜单类型  1目录 2 菜单 3 按钮 4特殊
     **/
    private Integer menuType;

    /**
     * 备注
     **/
    private String remarks;

    /**
     * 子菜单
     **/
    private List<AdminMenuVO> childMenu;

}
