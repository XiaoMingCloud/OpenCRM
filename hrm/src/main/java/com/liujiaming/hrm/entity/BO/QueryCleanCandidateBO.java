package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class QueryCleanCandidateBO {

    /**
     * 候选人状态
     **/
    private List<Integer> status;

    /**
     * 天数
     **/
    private Integer day;

}
