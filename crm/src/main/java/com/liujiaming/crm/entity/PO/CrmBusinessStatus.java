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
 * 商机状态
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-27
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_business_status")
/** CrmBusinessStatus对象 **/
public class CrmBusinessStatus implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "status_id", type = IdType.AUTO)
    private Integer statusId;

    /**
     * 商机状态类别ID
     **/
    private Integer typeId;

    /**
     * 标识
     **/
    private String name;

    /**
     * 赢单率
     **/
    private String rate;

    /**
     * 排序
     **/
    private Integer orderNum;


}
