package com.liujiaming.hrm.entity.VO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class QueryHistorySalaryListVO {

    @TableId(value = "s_record_id", type = IdType.AUTO)
    /** 历史薪资id **/
    private Integer sRecordId;

    /**
     * 报表标题
     **/
    private String title;

    /**
     * 计薪人数
     **/
    private Integer num;

    /**
     * 预计应发工资
     **/
    private BigDecimal expectedPaySalary;

    /**
     * 个人所得税
     **/
    private BigDecimal personalTax;

    /**
     * 预计实发工资
     **/
    private BigDecimal realPaySalary;

    /**
     * 审批记录id
     **/
    private Integer examineRecordId;

    /**
     * 状态状态 0待审核、1通过、2拒绝、3审核中 4:撤回 5 未提交
     **/
    private Integer checkStatus;

    /**
     * 创建id
     **/
    private Long createUserId;

}
