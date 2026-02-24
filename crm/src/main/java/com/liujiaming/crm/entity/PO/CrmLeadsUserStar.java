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
 * 用户线索标星关系表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-21
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_leads_user_star")
/** CrmLeadsUserStar对象 **/
public class CrmLeadsUserStar implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 用户id
     **/
    private Long userId;

    /**
     * 线索ID
     **/
    private Integer leadsId;


}
