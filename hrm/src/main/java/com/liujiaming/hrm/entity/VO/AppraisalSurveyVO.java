package com.liujiaming.hrm.entity.VO;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
public class AppraisalSurveyVO {


    private Integer appraisalId;

    /**
     * 考核名称
     **/
    private String appraisalName;

    /**
     * 考核表模板id
     **/
    private Integer tableId;

    private String appraisalTime;

    /**
     * 考核模板名称
     **/
    private String tableName;

    /**
     * 考核开始时间
     **/
    private Date startTime;

    /**
     * 考核结束时间
     **/
    private Date endTime;

    /**
     * 等级分布
     **/
    private List<ScoreLevelsBean> scoreLevels;

    @Getter
    @Setter
    public static class ScoreLevelsBean {

        /**
         * 等级id
         **/
        private int levelId;
        /**
         * 等级名称
         **/
        private String levelName;
        /**
         * 数量
         **/
        private int num;
    }
}
