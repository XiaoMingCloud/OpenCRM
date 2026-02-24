package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import com.liujiaming.core.feign.admin.entity.SimpleDept;
import com.liujiaming.core.feign.admin.entity.SimpleUser;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 员工拥有以及锁定客户数限制
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-29
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_customer_setting")
/** CrmCustomerSetting对象 **/
public class CrmCustomerSetting implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     **/
    @TableId(value = "setting_id", type = IdType.AUTO)
    private Integer settingId;

    /**
     * 规则名称
     **/
    private String settingName;

    /**
     * 可拥有客户数量
     **/
    private Integer customerNum;

    /**
     * 适用范围
     **/
    @TableField(exist = false)
    private String range;

    /**
     * 成交客户是否占用数量 0 不占用 1 占用
     **/
    private Integer customerDeal;

    /**
     * 类型 1 拥有客户数限制 2 锁定客户数限制
     **/
    private Integer type;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;
    /**
     * 部门列表
     **/
    @TableField(exist = false)
    private List<SimpleDept> deptIds;

    /**
     * 用户列表
     **/
    @TableField(exist = false)
    private List<SimpleUser> userIds;


}
