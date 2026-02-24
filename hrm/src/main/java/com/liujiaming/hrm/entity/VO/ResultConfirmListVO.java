package com.liujiaming.hrm.entity.VO;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
public class ResultConfirmListVO {

    /**
     * 绩效id
     **/
    private Integer appraisalId;

    /**
     * 绩效名称
     **/
    private String appraisalName;

    /**
     * 开始时间
     **/
    private Date startTime;

    /**
     * 结束时间
     **/
    private Date endTime;

    /**
     * 考核时间
     **/
    private String appraisalTime;

    /**
     * 总数
     **/
    private Integer totalNum;

    /**
     * 待确认数
     **/
    private Integer waitingNum;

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
