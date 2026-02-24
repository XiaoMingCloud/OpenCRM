package com.liujiaming.examine.entity.PO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 审批条件扩展字段表
 * </p>
 *
 * @author liujiaming
 * @since 2024-11-18
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_examine_condition_data")
/** ExamineConditionData对象 **/
public class ExamineConditionData implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 条件ID
     **/
    private Integer conditionId;

    /**
     * 审批流程ID
     **/
    private Integer flowId;

    /**
     * 字段ID
     **/
    private Integer fieldId;

    /**
     * 字段中文名
     **/
    private String name;

    /**
     * 字段类型 1 单行文本 2 多行文本 3 单选 4日期 5 数字 6 小数 7 手机  8 文件 9 多选 10 人员 11 附件 12 部门 13 日期时间 14 邮箱 15客户 16 商机 17 联系人 18 地图 19 产品类型 20 合同 21 回款计划
     **/
    private Integer type;

    /**
     * 字段名称
     **/
    private String fieldName;

    /**
     * 连接条件 1 等于 2 大于 3 小于 4 大于等于 5 小于等于 6 两者之间 7 包含 8 员工/部门/角色 11完全等于
     **/
    private Integer conditionType;

    /**
     * 值，json数组格式
     **/
    private String value;

    /**
     * 批次ID
     **/
    private String batchId;


    @TableField(exist = false)
    /** 原始json字符串值 **/
    private String backupValue;


}
