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
 * 员工拥有以及锁定客户员工关联表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-29
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_customer_setting_user")
/** CrmCustomerSettingUser对象 **/
public class CrmCustomerSettingUser implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     **/
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 客户规则限制ID
     **/
    private Integer settingId;

    /**
     * 用户id
     **/
    private Long userId;

    /**
     * 部门ID
     **/
    private Integer deptId;

    /**
     * 1 员工 2 部门
     **/
    private Integer type;

}
