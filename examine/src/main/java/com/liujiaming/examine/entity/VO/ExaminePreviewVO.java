package com.liujiaming.examine.entity.VO;

import lombok.Data;

import java.util.List;

/**
 * @author liujiaming
 * @date 2024/12/23
 */
@Data
public class ExaminePreviewVO {


    /**
     * 备注
     **/
    private String remarks;

    /**
     * 审批流预览信息
     */
    private List<ExamineFlowVO> examineFlowList;

}
