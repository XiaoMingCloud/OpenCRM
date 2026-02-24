package com.liujiaming.hrm.entity.VO;

import lombok.Data;

import java.util.List;

/**
 * 团队概况饼状图属性
 *
 * @author liujiaming
 */
@Data
public class TeamSurveyVO {


    /**
     * 员工状态占比
     **/
    private List<TeamSurveyPropertiesVO> statusAnalysis;

    /**
     * 男女比例占比
     **/
    private List<TeamSurveyPropertiesVO> sexAnalysis;

    /**
     * 成员年龄占比
     **/
    private List<TeamSurveyPropertiesVO> ageAnalysis;

    /**
     * 成员司龄占比
     **/
    private List<TeamSurveyPropertiesVO> companyAgeAnalysis;
}
