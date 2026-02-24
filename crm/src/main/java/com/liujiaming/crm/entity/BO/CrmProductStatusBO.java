package com.liujiaming.crm.entity.BO;

import lombok.Data;
import lombok.ToString;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author liujiaming
 * 产品状态BO
 */
@Data
@ToString
/** 产品状态BO **/
public class CrmProductStatusBO {
    /**
     * ID列表
     **/
    @NotNull
    private List<Integer> ids;

    /**
     * 状态
     **/
    @NotNull
    private Integer status;
}
