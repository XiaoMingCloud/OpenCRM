package com.liujiaming.hrm.entity.VO;

import com.liujiaming.hrm.entity.PO.HrmSalaryConfig;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
public class QueryInItConfigVO {

    /**
     * 其他初始化配置
     **/
    private HrmSalaryConfig otherInitConfig;

    /**
     * 状态初始化配置
     **/
    private Map<Integer, Integer> statusInitConfig;
}
