package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UpdateCandidatePostBO {

    /**
     * 候选人id数组
     **/
    private List<Integer> candidateIds;

    /**
     * 职位id
     **/
    private Integer postId;

}
