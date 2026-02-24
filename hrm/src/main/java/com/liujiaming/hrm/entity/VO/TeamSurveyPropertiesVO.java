package com.liujiaming.hrm.entity.VO;

import lombok.Builder;
import lombok.Data;

/**
 * 团队概况饼状图属性
 *
 * @author liujiaming
 */
@Data
@Builder
public class TeamSurveyPropertiesVO {


    /**
     * 分类
     **/
    private String name;

    /**
     * 比例
     **/
    private String proportion;

    /**
     * 数量
     **/
    private Long count;
}
