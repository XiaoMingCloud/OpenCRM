package com.liujiaming.admin.entity.BO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdminDeleteByBatchIdBO {
    /**
     * 批次ID
     **/
    private String batchId;

    /**
     * 1 附件 2 图片
     **/
    private Integer type;
}
