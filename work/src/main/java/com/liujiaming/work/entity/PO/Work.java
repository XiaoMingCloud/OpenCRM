package com.liujiaming.work.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import com.liujiaming.work.entity.BO.WorkOwnerRoleBO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 项目表
 * </p>
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_work")
public class Work implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 项目ID
     **/
    @TableId(value = "work_id", type = IdType.AUTO)
    private Integer workId;

    /**
     * 项目名字
     **/
    private String name;

    /**
     * 状态 1启用 3归档 2 删除
     **/
    private Integer status;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)  //自动填充字段 配置文件里面已经进行配置
    private Date createTime;

    /**
     * 更新时间
     **/
    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;

    /**
     * 创建人ID
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 描述
     **/
    private String description;

    /**
     * 颜色
     **/
    private String color;

    /**
     * 是否所有人可见 1 是 0 否
     **/
    private Integer isOpen;

    /**
     * 公开项目成员角色id
     **/
    private Integer ownerRole;

    /**
     * 归档时间
     **/
    private Date archiveTime;

    /**
     * 删除时间
     **/
    private Date deleteTime;

    /**
     * 是否是系统自带封面 0不是 1是
     **/
    private Integer isSystemCover;

    /**
     * 项目封面路径 仅系统自带封面需要
     **/
    private String coverUrl;


    /*批次id*/
    private String batchId;

    /*
     * 项目成员id 列表，以逗号分割 */
    /**
     * 项目成员
     **/
    private String ownerUserId;

    /**
     * 项目成员列表
     **/
    @TableField(exist = false)
    private List<WorkOwnerRoleBO> WorkOwnerRoleList;


}
