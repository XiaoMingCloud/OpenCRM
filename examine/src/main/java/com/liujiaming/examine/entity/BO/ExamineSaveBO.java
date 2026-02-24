package com.liujiaming.examine.entity.BO;

import lombok.Data;

import java.util.List;

@Data
/** 审批数据保存BO **/
public class ExamineSaveBO {


    /**
     * 审批ID
     **/
    private Long examineId;

    /**
     * 0 OA 1 合同 2 回款 3发票 4薪资 5 采购审核 6采购退货审核 7销售审核 8 销售退货审核 9付款单审核10 回款单审核11盘点审核12调拨审核
     **/
    private Integer label;

    /**
     * 审批名称
     **/
    private String examineName;

    /**
     * 图标
     **/
    private String examineIcon;

    /**
     * 审核拒绝后的处理方式 1 返回初始层级 2 从拒绝层级开始
     **/
    private Integer recheckType;

    /**
     * 用户列表
     **/
    private List<Long> userList;

    /**
     * 部门列表
     **/
    private List<Integer> deptList;

    /**
     * 审批管理员列表
     **/
    private List<Long> managerList;

    /**
     * 1 正常 2 停用 3 删除
     **/
    private Integer status = 1;

    /**
     * 备注
     **/
    private String remarks;

    /**
     * 1 普通审批 2 请假审批 3 出差审批 4 加班审批 5 差旅报销 6 借款申请 0 自定义审批
     **/
    private Integer oaType;

    /**
     * 审批节点数据
     **/
    private List<ExamineDataSaveBO> dataList;
}
