package com.liujiaming.crm.entity.PO;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 公海收回规则表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-29
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_customer_pool_rule")
/** CrmCustomerPoolRule对象 **/
public class CrmCustomerPoolRule implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 收回规则id
     **/
    @TableId(value = "rule_id", type = IdType.AUTO)
    private Integer ruleId;

    /**
     * 公海id
     **/
    private Integer poolId;

    /**
     * 收回规则判断类型 1跟进记录 2商机 3成交状态
     **/
    private Integer type;

    /**
     * 已成交客户是否进入公海 0不进入 1进入
     **/
    private Integer dealHandle;

    /**
     * 有商机客户是否进入公海 0不进入 1进入
     **/
    private Integer businessHandle;

    /**
     * 客户级别设置 1全部 2根据级别分别设置
     **/
    private Integer customerLevelSetting;

    /**
     * 客户级别 1全部
     **/
    private String level;

    /**
     * 设置ID
     **/
    @TableField(exist = false)
    private List<JSONObject> levelSetting;

    /**
     * 公海规则限制天数
     **/
    private Integer limitDay;


}
