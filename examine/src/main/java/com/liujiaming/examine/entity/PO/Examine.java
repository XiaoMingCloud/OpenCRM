package com.liujiaming.examine.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 审批表
 * </p>
 *
 * @author liujiaming
 * @since 2024-11-18
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_examine")
/** Examine对象 **/
public class Examine implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 审批ID
     **/
    @TableId(value = "examine_id", type = IdType.AUTO)
    private Long examineId;

    /**
     * examineInitId
     **/
    private Long examineInitId;

    /**
     * 0 OA 1 合同 2 回款 3发票 4薪资 5 采购审核 6采购退货审核 7销售审核 8 销售退货审核 9付款单审核10 回款单审核11盘点审核12调拨审核
     **/
    private Integer label;

    /**
     * 图标
     **/
    private String examineIcon;

    /**
     * 审批名称
     **/
    private String examineName;

    /**
     * 撤回之后重新审核操作 1 从第一层开始 2 从拒绝的层级开始
     **/
    private Integer recheckType;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 创建人
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 1 正常 2 停用 3 删除
     **/
    private Integer status;

    /**
     * 批次ID
     **/
    private String batchId;

    /**
     * 修改时间
     **/
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    /**
     * 修改人
     **/
    private Long updateUserId;

    /**
     * 备注
     **/
    private String remarks;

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


}
