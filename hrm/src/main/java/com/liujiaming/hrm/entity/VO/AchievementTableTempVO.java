package com.liujiaming.hrm.entity.VO;

import com.liujiaming.hrm.entity.PO.HrmAchievementSeg;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class AchievementTableTempVO {

    /**
     * 模板id
     **/
    private Integer tableId;

    /**
     * 考核名称
     **/
    private String tableName;

    /**
     * 1 OKR模板 2 KPI模板
     **/
    private Integer type;

    /**
     * 考核表描述
     **/
    private String description;

    /**
     * 是否员工填写权重 0 否 1 是
     **/
    private Integer isEmpWeight;


    /**
     * 固定考核项模板
     **/
    private List<HrmAchievementSeg> fixedSegListTemp;

    /**
     * 非固定考核项模板
     **/
    private List<HrmAchievementSeg> noFixedSegListTemp;


}
