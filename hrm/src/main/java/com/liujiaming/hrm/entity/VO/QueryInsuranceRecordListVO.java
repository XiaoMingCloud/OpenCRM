package com.liujiaming.hrm.entity.VO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class QueryInsuranceRecordListVO {

    @TableId(value = "i_record_id", type = IdType.AUTO)
    private Integer iRecordId;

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
     * 参保人数
     **/
    private Integer num;

    private Integer status;

    /**
     * 个人社保金额
     **/
    private BigDecimal personalInsuranceAmount;

    /**
     * 个人公积金金额
     **/
    private BigDecimal personalProvidentFundAmount;

    /**
     * 公司社保金额
     **/
    private BigDecimal corporateInsuranceAmount;

    /**
     * 公司社保金额
     **/
    private BigDecimal corporateProvidentFundAmount;

    /**
     * 停保人数
     **/
    private Integer stopNum;

}
