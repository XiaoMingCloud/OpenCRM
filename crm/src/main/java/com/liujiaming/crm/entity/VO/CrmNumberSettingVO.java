package com.liujiaming.crm.entity.VO;

import com.liujiaming.crm.entity.PO.CrmNumberSetting;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
 * @author liujiaming
 * 编号设置VO
 */
@ToString
@Data
/** 应用管理设置 **/
public class CrmNumberSettingVO {

    /**
     * 主键ID
     **/
    private Integer settingId;

    /**
     * 状态
     **/
    private Integer status;

    /**
     * 编号类型
     **/
    private String label;

    /**
     * 规则集列表
     **/
    private List<CrmNumberSetting> setting;
}
