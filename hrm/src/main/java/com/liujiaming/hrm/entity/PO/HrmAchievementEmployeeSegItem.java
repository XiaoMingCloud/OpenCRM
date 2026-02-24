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
 * 员工考核项选项
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_achievement_employee_seg_item")
/** HrmAchievementEmployeeSegItem对象 **/
public class HrmAchievementEmployeeSegItem implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "item_id", type = IdType.AUTO)
    private Integer itemId;

    private Integer segId;

    /**
     * 模板考核子项项id(新添加的是0)
     **/
    private Integer tempItemId;

    /**
     * 选项名称
     **/
    private String itemName;

    /**
     * 值
     **/
    private String value;

    private Integer sort;


}
