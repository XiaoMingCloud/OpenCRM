package com.liujiaming.bi.entity.PO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 业绩目标
 * </p>
 *
 * @author liujiaming
 * @since 2024-07-22
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_achievement")
/** CrmAchievement对象 **/
public class CrmAchievement implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "achievement_id", type = IdType.AUTO)
    private Integer achievementId;

    /**
     * 对象ID
     **/
    private Integer objId;

    /**
     * 对象名称
     **/
    @TableField(exist = false)
    private String objName;

    /**
     * 对象ID数组
     **/
    @TableField(exist = false)
    private List<Integer> objIds;

    /**
     * 1公司2部门3员工
     **/
    private Integer type;

    /**
     * 年
     **/
    private String year;

    /**
     * 一月
     **/
    private BigDecimal january;

    /**
     * 二月
     **/
    private BigDecimal february;

    /**
     * 三月
     **/
    private BigDecimal march;

    /**
     * 四月
     **/
    private BigDecimal april;

    /**
     * 五月
     **/
    private BigDecimal may;

    /**
     * 六月
     **/
    private BigDecimal june;

    /**
     * 七月
     **/
    private BigDecimal july;

    /**
     * 八月
     **/
    private BigDecimal august;

    /**
     * 九月
     **/
    private BigDecimal september;

    /**
     * 十月
     **/
    private BigDecimal october;

    /**
     * 十一月
     **/
    private BigDecimal november;

    /**
     * 十二月
     **/
    private BigDecimal december;

    /**
     * 1销售（目标）2回款（目标）
     **/
    private Integer status;

    /**
     * 年目标
     **/
    private BigDecimal yeartarget;


}
