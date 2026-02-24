package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * crm团队成员表
 *
 * </p>
 *
 * @author liujiaming
 * @since 2021-04-07
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_team_members")
/** CrmTeamMembers对象 **/
public class CrmTeamMembers implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 类型，同crm类型
     **/
    private Integer type;

    /**
     * 对应类型主键ID
     **/
    private Integer typeId;

    /**
     * 用户ID
     **/
    private Long userId;

    /**
     * 团队成员类型 1 只读 2 读写 3 负责人
     **/
    private Integer power;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 过期时间
     **/
    private Date expiresTime;


}
