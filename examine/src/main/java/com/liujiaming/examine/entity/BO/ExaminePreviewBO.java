package com.liujiaming.examine.entity.BO;

import lombok.Data;

import java.util.Map;

/**
 * @author liujiaming
 * @date 2024/12/15
 */
@Data
/** 预览审批流程BO **/
public class ExaminePreviewBO {

    /**
     * 0 OA 1 合同 2 回款 3发票 4薪资 5 采购审核 6采购退货审核 7销售审核 8 销售退货审核 9付款单审核10 回款单审核11盘点审核12调拨审核
     **/
    private Integer label;

    /**
     * 审批数据
     **/
    private Map<String, Object> dataMap;

    /**
     * 审批记录id
     **/
    private Integer recordId;

    /**
     * 审批id
     **/
    private Long examineId;

    /**
     * 是否初始审批 0是 1否
     **/
    private Integer status;

    /**
     * 审批发起人
     **/
    private Long ownerUserId;
}
