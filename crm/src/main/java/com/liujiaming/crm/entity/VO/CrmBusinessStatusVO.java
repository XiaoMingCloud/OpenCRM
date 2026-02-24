package com.liujiaming.crm.entity.VO;

import com.liujiaming.crm.entity.PO.CrmBusinessStatus;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
 * @author liujiaming
 */
@Data
@ToString
/** crm商机状态VO **/
public class CrmBusinessStatusVO {

    /**
     * 商机ID
     **/
    public Integer businessId;

    /**
     * 商机状态ID
     **/
    public Integer statusId;

    /**
     * 1赢单2输单3无效
     **/
    public Integer isEnd;

    /**
     * 状态备注
     **/
    public String statusRemark;

    public List<CrmBusinessStatus> statusList;
}
