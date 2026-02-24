package com.liujiaming.examine.entity.PO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 审批流程角色审批记录表
 * </p>
 *
 * @author liujiaming
 * @since 2024-11-18
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_examine_flow_role")
/** ExamineFlowRole对象 **/
public class ExamineFlowRole implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 审核流程ID
     **/
    private Integer flowId;

    /**
     * 角色ID
     **/
    private Integer roleId;

    /**
     * 2 会签 3 或签
     **/
    private Integer type;

    /**
     * 批次ID
     **/
    private String batchId;


}
