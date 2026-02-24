package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * <p>
 *
 * </p>
 *
 * @author guomenghao
 * @since 2021/03/19/10:56
 */
@Getter
@Setter
public class QueryLevelIdByScoreBO {
    /**
     * 员工考核id
     **/
    @NotNull
    private Integer employeeAppraisalId;
    /**
     * 评分
     **/
    private BigDecimal score;
}
