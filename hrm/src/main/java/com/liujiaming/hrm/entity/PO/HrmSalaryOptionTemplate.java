package com.liujiaming.hrm.entity.PO;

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
 * 系统薪资项模板
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-26
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_salary_option_template")
/** HrmSalaryOptionTemplate对象 **/
public class HrmSalaryOptionTemplate implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 薪资项编码
     **/
    private Integer code;

    /**
     * 薪资项父编码
     **/
    private Integer parentCode;

    /**
     * 名称
     **/
    private String name;

    /**
     * 备注
     **/
    private String remarks;

    /**
     * 是否固定 0 否 1 是
     **/
    private Integer isFixed;

    /**
     * 是否加项 0 减 1 加
     **/
    private Integer isPlus;

    /**
     * 是否计税 0 否 1 是
     **/
    private Integer isTax;

    /**
     * 是否展示 0 否 1 是
     **/
    private Integer isShow;

    /**
     * 是否参与薪资计算 0 否 1 是
     **/
    private Integer isCompute;

    /**
     * 是否开启 0 否 1 是
     **/
    @TableField(exist = false)
    private Integer isOpen;


}
