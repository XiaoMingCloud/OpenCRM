package com.liujiaming.admin.entity.PO;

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
 * 部门表
 * </p>
 *
 * @author liujiaming
 * @since 2024-06-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_admin_dept")
/** AdminDept对象 **/
public class AdminDept implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "dept_id", type = IdType.AUTO)
    private Integer deptId;

    /**
     * 父级ID 顶级部门为0
     **/
    private Integer pid;

    /**
     * 部门名称
     **/
    private String name;

    /**
     * 排序 越大越靠后
     **/
    private Integer num;

    /**
     * 部门备注
     **/
    private String remark;

    /**
     * 部门负责人
     **/
    private Long ownerUserId;

    /**
     * 当前部门在职人数
     **/
    @TableField(exist = false)
    private Integer currentNum;


}
