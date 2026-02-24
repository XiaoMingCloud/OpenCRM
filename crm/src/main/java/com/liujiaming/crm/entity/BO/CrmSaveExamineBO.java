package com.liujiaming.crm.entity.BO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CrmSaveExamineBO {

    @TableId(value = "examine_id", type = IdType.AUTO)
    private Integer examineId;

    /**
     * 1 合同 2 回款 3发票 4薪资 5 采购审核 6采购退货审核 7销售审核 8 销售退货审核 9付款单审核10 回款单审核11盘点审核12调拨审核
     **/
    private Integer categoryType;

    /**
     * 审核类型 1 固定审批 2 授权审批
     **/
    private Integer examineType;

    /**
     * 审批流名称
     **/
    private String name;

    /**
     * 流程说明
     **/
    private String remarks;

    /**
     * 部门ID
     **/
    private List<Integer> deptIds;

    /**
     * 员工Id
     **/
    private List<Long> userIds;

    /**
     * 步骤
     **/
    private List<Step> step;


    @Getter
    @Setter
    public static class Step {
        private Integer stepType;
        private List<Long> checkUserId;
    }


}
