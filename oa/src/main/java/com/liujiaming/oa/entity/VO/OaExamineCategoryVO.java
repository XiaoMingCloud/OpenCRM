package com.liujiaming.oa.entity.VO;

import com.liujiaming.core.feign.admin.entity.SimpleDept;
import com.liujiaming.core.feign.admin.entity.SimpleUser;
import com.liujiaming.oa.entity.PO.OaExamineStep;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @author liujiaming
 * @date 2024/9/25
 */
@Data
public class OaExamineCategoryVO {

    private Integer categoryId;

    /**
     * 名称
     **/
    private String title;

    /**
     * 描述
     **/
    private String remarks;

    /**
     * 图标
     **/
    private String icon;

    /**
     * 1 普通审批 2 请假审批 3 出差审批 4 加班审批 5 差旅报销 6 借款申请 0 自定义审批
     **/
    private Integer type;

    /**
     * 创建人ID
     **/
    private Long createUserId;

    /**
     * 1启用，0禁用
     **/
    private Integer status;

    /**
     * 1为系统类型，不能删除
     **/
    private Integer isSys;

    /**
     * 1固定2自选
     **/
    private Integer examineType;

    private List<SimpleUser> userList;

    private List<SimpleDept> deptList;

    /**
     * 创建时间
     **/
    private Date createTime;

    /**
     * 更新时间
     **/
    private Date updateTime;

    /**
     * 1已删除
     **/
    private Integer isDeleted;

    /**
     * 删除时间
     **/
    private Date deleteTime;

    /**
     * 删除人ID
     **/
    private Long deleteUserId;

    private List<OaExamineStep> stepList;


}
