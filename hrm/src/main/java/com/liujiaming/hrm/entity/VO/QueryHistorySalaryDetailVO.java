package com.liujiaming.hrm.entity.VO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.liujiaming.core.entity.BasePage;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Getter
@Setter
public class QueryHistorySalaryDetailVO {

    @TableId(value = "s_record_id", type = IdType.AUTO)
    private Integer sRecordId;

    /**
     * 报表标题
     **/
    private String title;

    /**
     * 年份
     **/
    private Integer year;

    /**
     * 月份
     **/
    private Integer month;

    /**
     * 计薪人数
     **/
    private Integer num;

    /**
     * 计薪开始时间
     **/
    private Date startTime;

    /**
     * 计薪结束日期
     **/
    private Date endTime;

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

    /**
     * 个人社保
     **/
    private BigDecimal personalInsuranceAmount;

    /**
     * 个人公积金
     **/
    private BigDecimal personalProvidentFundAmount;

    /**
     * 企业社保
     **/
    private BigDecimal corporateInsuranceAmount;

    /**
     * 企业公积金
     **/
    private BigDecimal corporateProvidentFundAmount;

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
     * 状态0 未审核 1 审核通过（归档） 2 待审核  3 审核中 4 审核拒绝 5 已撤回
     **/
    private Integer status;

    /**
     * 薪资项表头
     **/
    private List<SalaryOptionHeadVO> salaryOptionHeadList;

    /**
     * 薪资项分页数据
     **/
    private BasePage<QuerySalaryPageListVO> pageData;

}
