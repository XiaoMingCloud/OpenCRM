package com.liujiaming.hrm.entity.PO;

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
 * 绩效考核项模板
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_achievement_seg")
/** HrmAchievementSeg对象 **/
public class HrmAchievementSeg implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 考核项id
     **/
    @TableId(value = "seg_id", type = IdType.AUTO)
    private Integer segId;

    private Integer tableId;

    /**
     * 考核项名称
     **/
    private String segName;

    /**
     * 是否固定 1 是 0 否
     **/
    private Integer isFixed;

    /**
     * 权重 -1 员工写权重比 0~100
     **/
    private BigDecimal weight;

    /**
     * 排序(前端排)
     **/
    private Integer sort;


    /**
     * 考核子项
     **/
    @TableField(exist = false)
    private List<HrmAchievementSegItem> items;


}
