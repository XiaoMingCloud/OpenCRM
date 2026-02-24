package com.liujiaming.examine.entity.VO;

import com.liujiaming.core.feign.admin.entity.SimpleUser;
import lombok.Data;

import java.util.List;

/**
 * @author liujiaming
 * @date 2024/12/18
 */
@Data
public class ExamineRecordVO {

    /**
     * 审批流程
     **/
    List<ExamineFlowDataVO> examineFlowList;
    /**
     * 业务类型
     **/
    private Integer label;
    /**
     * 是否有撤回权限  1 是 0否
     **/
    private Integer isRecheck;
    /**
     * 是否有审批权限  1 是 0否
     **/
    private Integer isCheck;
    /**
     * 审批创建人
     **/
    private SimpleUser createUser;


}
