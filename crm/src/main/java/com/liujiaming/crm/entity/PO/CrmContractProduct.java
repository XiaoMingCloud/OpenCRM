package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 合同产品关系表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-27
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_contract_product")
/** CrmContractProduct对象 **/
public class CrmContractProduct implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "r_id", type = IdType.AUTO)
    private Integer rId;

    /**
     * 合同ID
     **/
    private Integer contractId;

    /**
     * 产品ID
     **/
    private Integer productId;

    /**
     * 产品单价
     **/
    private BigDecimal price;

    /**
     * 销售价格
     **/
    private BigDecimal salesPrice;

    /**
     * 数量
     **/
    private BigDecimal num;

    /**
     * 折扣
     **/
    private BigDecimal discount;

    /**
     * 小计（折扣后价格）
     **/
    private BigDecimal subtotal;

    /**
     * 单位
     **/
    private String unit;


    /**
     * 产品名称
     **/
    @TableField(exist = false)
    private String name;

    /**
     * 产品类型名称
     **/
    @TableField(exist = false)
    private String categoryName;


}
