package com.liujiaming.admin.common;

/**
 * 角色类型枚举
 *
 * @author liujiaming
 */
public enum AdminRoleTypeEnum {


    /**
     * 自定义
     **/
    CUSTOM(0),
    /**
     * 管理员
     **/
    MANAGER(1),
    /**
     * 客户经理
     **/
    CUSTOMER_MANAGER(2),
    /**
     * 人事
     **/
    PERSONNEL(3),
    /**
     * 财务
     **/
    FINANCE(4),
    /**
     * 工作
     **/
    WORK(5),
    /**
     * 办公自动化
     **/
    OA(7),
    /**
     * 项目
     **/
    PROJECT(8),
    /**
     * 人力资源管理
     **/
    HRM(9),
    /**
     * 进销存（采购、销售和库存管理）
     **/
    JXC(10);

    private Integer type;

    AdminRoleTypeEnum(Integer type) {
        this.type = type;
    }

    public static AdminRoleTypeEnum parse(Integer type) {
        for (AdminRoleTypeEnum typeEnum : values()) {
            if (typeEnum.getType().equals(type)) {
                return typeEnum;
            }
        }
        return null;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

}
