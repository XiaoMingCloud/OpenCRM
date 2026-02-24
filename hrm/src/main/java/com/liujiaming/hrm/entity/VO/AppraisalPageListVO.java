package com.liujiaming.hrm.entity.VO;

import com.liujiaming.hrm.entity.PO.HrmAchievementAppraisal;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
public class AppraisalPageListVO extends HrmAchievementAppraisal {

    /**
     * 考核模板名称
     **/
    private String tableName;

    /**
     * 考核范围
     **/
    private String appraisalRange;

    /**
     * 统计
     **/
    private Map<Integer, Long> statistics;

    /**
     * 是否可以归档 0 否 1 是
     **/
    private Integer isArchive;


}
