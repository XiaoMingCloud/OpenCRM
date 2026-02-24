package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 考核项选项
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_achievement_seg_item")
/** HrmAchievementSegItem对象 **/
public class HrmAchievementSegItem implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "item_id", type = IdType.AUTO)
    /** 考核子项id **/
    private Integer itemId;

    /**
     * 考核项id
     **/
    private Integer segId;

    /**
     * 选项名称
     **/
    private String itemName;

    /**
     * 排序
     **/
    private Integer sort;


}
