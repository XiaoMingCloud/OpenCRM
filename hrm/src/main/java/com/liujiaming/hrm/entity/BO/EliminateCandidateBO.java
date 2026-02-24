package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class EliminateCandidateBO {

    /**
     * 候选人id
     **/
    private List<Integer> candidateIds;

    /**
     * 淘汰原因
     **/
    private String eliminate;

    /**
     * 备注
     **/
    private String remarks;
}
