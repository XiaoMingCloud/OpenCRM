package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 绩效考核表模板
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_achievement_table")
/** HrmAchievementTable对象 **/
public class HrmAchievementTable implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "table_id", type = IdType.AUTO)
    private Integer tableId;

    /**
     * 考核名称
     **/
    private String tableName;

    /**
     * 1 OKR模板 2 KPI模板
     **/
    private Integer type;

    /**
     * 考核表描述
     **/
    private String description;

    /**
     * 1 使用 0 删除
     **/
    private Integer status;

    /**
     * 是否员工填写权重 0 否 1 是
     **/
    private Integer isEmpWeight;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;


}
