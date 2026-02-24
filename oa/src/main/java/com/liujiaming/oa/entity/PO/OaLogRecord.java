package com.liujiaming.oa.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * 日志关联销售简报表
 * </p>
 *
 * @author liujiaming
 * @since 2024-07-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_oa_log_record")
/** OaLogRecord对象 **/
public class OaLogRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    private Integer logId;

    /**
     * 客户数量
     **/
    private Integer customerNum;

    /**
     * 商机数量
     **/
    private Integer businessNum;

    /**
     * 合同数量
     **/
    private Integer contractNum;

    /**
     * 回款金额
     **/
    private BigDecimal receivablesMoney;

    /**
     * 跟进记录
     **/
    private Integer activityNum;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;


}
