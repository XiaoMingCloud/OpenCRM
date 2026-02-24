package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 考评规则等级
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_achievement_appraisal_score_level")
/** HrmAchievementAppraisalScoreLevel对象 **/
public class HrmAchievementAppraisalScoreLevel implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "level_id", type = IdType.AUTO)
    private Integer levelId;

    /**
     * 考核id
     **/
    private Integer appraisalId;

    /**
     * 等级名称
     **/
    private String levelName;

    /**
     * 最小分数
     **/
    private BigDecimal minScore;

    /**
     * 最大分数
     **/
    private BigDecimal maxScore;

    /**
     * 最小人数比例
     **/
    private Integer minNum;

    /**
     * 最大人数比例
     **/
    private Integer maxNum;

    private Integer sort;


}
