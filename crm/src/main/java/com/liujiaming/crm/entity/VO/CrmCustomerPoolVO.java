package com.liujiaming.crm.entity.VO;

import com.liujiaming.core.feign.admin.entity.SimpleDept;
import com.liujiaming.core.feign.admin.entity.SimpleUser;
import com.liujiaming.crm.entity.PO.CrmCustomerPool;
import com.liujiaming.crm.entity.PO.CrmCustomerPoolFieldSetting;
import com.liujiaming.crm.entity.PO.CrmCustomerPoolRule;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
/** crm客户列表页 **/
public class CrmCustomerPoolVO extends CrmCustomerPool {

    /**
     * 客户数量
     **/
    private Integer customerNum;

    /**
     * 管理员
     **/
    private List<SimpleUser> adminUser;

    /**
     * 公海规则员工成员
     **/
    private List<SimpleUser> memberUser;

    /**
     * 公海规则部门成员
     **/
    private List<SimpleDept> memberDept;

    /**
     * 规则
     **/
    private List<CrmCustomerPoolRule> rule;

    /**
     * 字段
     **/
    private List<CrmCustomerPoolFieldSetting> field;
}
