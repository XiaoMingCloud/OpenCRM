package com.liujiaming.crm.entity.VO;

import com.liujiaming.crm.entity.PO.CrmActivity;
import lombok.Data;

import java.util.List;

@Data
/** 活动记录VO **/
public class CrmActivityVO {

    /**
     * time
     **/
    private String time;

    /**
     * list
     **/
    private List<CrmActivity> list;

    /**
     * 是否最后一页
     **/
    private Boolean lastPage;
}
