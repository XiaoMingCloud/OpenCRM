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
 * 公海列表页字段设置表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-29
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_customer_pool_field_setting")
/** CrmCustomerPoolFieldSetting对象 **/
public class CrmCustomerPoolFieldSetting implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "setting_id", type = IdType.AUTO)
    private Integer settingId;

    /**
     * 公海id
     **/
    private Integer poolId;

    /**
     * 字段id
     **/
    private Integer fieldId;

    /**
     * 字段中文名称
     **/
    private String name;

    /**
     * 字段名称
     **/
    private String fieldName;

    /**
     * 字段类型 1 单行文本 2 多行文本 3 单选 4日期 5 数字 6 小数 7 手机  8 文件 9 多选 10 人员 11 附件 12 部门 13 日期时间 14 邮箱 15客户 16 商机 17 联系人 18 地图 19 产品类型 20 合同 21 回款计划
     **/
    private Integer type;

    /**
     * 是否隐藏 0不隐藏 1隐藏
     **/
    private Integer isHidden;


}
