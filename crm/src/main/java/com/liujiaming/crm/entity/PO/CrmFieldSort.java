package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Objects;

/**
 * <p>
 * 字段排序表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-19
 */
@Data
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_field_sort")
/** CrmFieldSort对象 **/
public class CrmFieldSort implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
     **/
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 字段ID
     **/
    private Integer fieldId;

    /**
     * 字段名称
     **/
    private String fieldName;

    /**
     * 名称
     **/
    private String name;

    /**
     * 标签 1 线索 2 客户 3 联系人 4 产品 5 商机 6 合同 7回款8.回款计划 18 发票
     **/
    private Integer label;

    /**
     * 字段类型
     **/
    private Integer type;

    /**
     * 字段宽度
     **/
    private Integer style;

    /**
     * 字段排序
     **/
    private Integer sort;

    /**
     * 用户id
     **/
    private Long userId;

    /**
     * 是否隐藏 0、不隐藏 1、隐藏
     **/
    private Integer isHide;


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CrmFieldSort that = (CrmFieldSort) o;
        return fieldName.equals(that.fieldName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fieldName);
    }
}
