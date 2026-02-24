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
 * 审批流程指定成员记录表
 * </p>
 *
 * @author liujiaming
 * @since 2024-11-18
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_examine_flow_member")
/** ExamineFlowMember对象 **/
public class ExamineFlowMember implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 审批流程ID
     **/
    private Integer flowId;

    /**
     * 审批人ID
     **/
    private Long userId;

    /**
     * 1 依次审批 2 会签 3 或签
     **/
    private Integer type;

    /**
     * 排序规则
     **/
    private Integer sort;

    /**
     * 批次ID
     **/
    private String batchId;


}
