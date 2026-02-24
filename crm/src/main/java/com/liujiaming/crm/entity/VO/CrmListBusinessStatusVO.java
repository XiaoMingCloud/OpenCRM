package com.liujiaming.crm.entity.VO;

import lombok.Data;
import lombok.ToString;

/**
 * @author liujiaming
 */
@Data
@ToString
/** crm商机状态VO **/
public class CrmListBusinessStatusVO {

    /**
     * 1赢单2输单3无效
     **/
    public Integer isEnd;

    /**
     * 状态备注
     **/
    public String statusName;

    /**
     * 当前进度
     **/
    public Integer currentProgress;

    /**
     * 总进度
     **/
    public Integer totalProgress;

}
