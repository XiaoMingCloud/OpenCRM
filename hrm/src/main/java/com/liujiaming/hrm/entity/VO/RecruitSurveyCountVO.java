package com.liujiaming.hrm.entity.VO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


/**
 * 招聘动态
 */
@Getter
@Setter
@AllArgsConstructor
public class RecruitSurveyCountVO {

    /**
     * 正在招聘职位
     **/
    Integer postCount;

    /**
     * 评选中
     **/
    Integer chooseCount;

    /**
     * 待入职
     **/
    Integer pendingEntryCount;

    /**
     * 已入职
     **/
    Integer haveJoinedCount;
}
