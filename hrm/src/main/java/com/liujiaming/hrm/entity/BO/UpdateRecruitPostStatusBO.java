package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateRecruitPostStatusBO {

    /**
     * 职位id
     **/
    private Integer postId;

    /**
     * 0 停止  1 启用
     **/
    private Integer status;

    /**
     * 停用原因
     **/
    private String reason;
}
