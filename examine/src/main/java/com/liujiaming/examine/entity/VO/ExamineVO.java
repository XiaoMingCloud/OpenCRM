package com.liujiaming.examine.entity.VO;

import com.liujiaming.core.feign.admin.entity.SimpleDept;
import com.liujiaming.core.feign.admin.entity.SimpleUser;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
/** Examine对象 **/
public class ExamineVO {

    /**
     * 审批ID
     **/
    private Long examineId;

    /**
     * 0 OA 1 合同 2 回款 3发票 4薪资 5 采购审核 6采购退货审核 7销售审核 8 销售退货审核 9付款单审核10 回款单审核11盘点审核12调拨审核
     **/
    private Integer label;

    /**
     * 图标
     **/
    private String examineIcon;

    /**
     * 撤回之后重新审核操作 1 从第一层开始 2 从拒绝的层级开始
     **/
    private Integer recheckType;

    /**
     * 审批名称
     **/
    private String examineName;

    /**
     * 创建时间
     **/
    private Date createTime;

    /**
     * 创建人ID
     **/
    private Long createUserId;

    /**
     * 创建人名称
     **/
    private String createUserName;

    /**
     * 创建人名称
     **/
    private String updateUserName;

    /**
     * 修改时间
     **/
    private Date updateTime;

    /**
     * 1 正常 2 停用 3 删除
     **/
    private Integer status;

    /**
     * 备注
     **/
    private String remarks;

    /**
     * 审批管理员列表
     **/
    private List<Long> managerList;

    /**
     * 可见范围（员工）
     **/
    private String userIds;

    /**
     * 可见范围（部门）
     **/
    private String deptIds;

    /**
     * 1 普通审批 2 请假审批 3 出差审批 4 加班审批 5 差旅报销 6 借款申请 0 自定义审批
     **/
    private Integer oaType;


    private List<SimpleUser> userList;

    private List<SimpleDept> deptList;
}
