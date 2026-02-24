package com.liujiaming.oa.entity.BO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GetExamineFieldBO {

    Integer examineId;
    /**
     * 1详情 2 编辑
     **/
    Integer isDetail;

    String type;
}
