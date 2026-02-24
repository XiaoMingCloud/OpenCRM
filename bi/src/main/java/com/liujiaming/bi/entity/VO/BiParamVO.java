package com.liujiaming.bi.entity.VO;

import com.liujiaming.core.feign.crm.entity.BiParams;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class BiParamVO extends BiParams {
    private String categoryId;
}
