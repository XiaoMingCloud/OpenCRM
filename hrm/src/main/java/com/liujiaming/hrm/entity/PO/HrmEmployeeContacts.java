package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 员工联系人
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_employee_contacts")
/** HrmEmployeeContacts对象 **/
public class HrmEmployeeContacts implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "contacts_id", type = IdType.AUTO)
    private Integer contactsId;

    private Integer employeeId;

    /**
     * 联系人名称
     **/
    private String contactsName;

    /**
     * 关系
     **/
    private String relation;

    /**
     * 联系人电话
     **/
    private String contactsPhone;

    /**
     * 联系人工作单位
     **/
    private String contactsWorkUnit;

    /**
     * 联系儿职务
     **/
    private String contactsPost;

    /**
     * 联系人地址
     **/
    private String contactsAddress;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    private Integer sort;


}
