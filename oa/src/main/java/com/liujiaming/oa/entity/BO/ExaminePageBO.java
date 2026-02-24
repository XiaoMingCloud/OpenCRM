package com.liujiaming.oa.entity.BO;

import com.liujiaming.core.entity.PageEntity;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class ExaminePageBO extends PageEntity {

    /**
     * 审批类型id
     **/
    private Integer categoryId;

    private Integer status;

    private Date startTime;

    private Date endTime;
}
