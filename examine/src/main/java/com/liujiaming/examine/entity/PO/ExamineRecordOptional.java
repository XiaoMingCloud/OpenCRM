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
 * 审核自选成员选择成员表
 * </p>
 *
 * @author liujiaming
 * @since 2024-12-02
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_examine_record_optional")
/** ExamineRecordOptional对象 **/
public class ExamineRecordOptional implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     **/
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 流程ID
     **/
    private Integer flowId;

    /**
     * 审核记录ID
     **/
    private Integer recordId;

    /**
     * 用户ID
     **/
    private Long userId;

    /**
     * 排序。从小到大
     **/
    private Integer sort;


}
