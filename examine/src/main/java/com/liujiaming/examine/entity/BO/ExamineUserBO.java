package com.liujiaming.examine.entity.BO;

import com.liujiaming.examine.entity.PO.ExamineFlow;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
/** 当前审批人BO **/
@Accessors(chain = true)
public class ExamineUserBO {

    /**
     * 当前审批人列表
     **/
    private List<Long> userList;

    /**
     * 当前审批角色
     **/
    private Integer roleId;

    /**
     * 审批类型
     **/
    private Integer type;

    /**
     * 审批流程
     **/
    private ExamineFlow examineFlow;
}
