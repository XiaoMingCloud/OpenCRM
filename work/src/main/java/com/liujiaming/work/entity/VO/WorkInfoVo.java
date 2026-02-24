package com.liujiaming.work.entity.VO;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.liujiaming.core.feign.admin.entity.SimpleUser;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @author liujiaming
 */
@Data
public class WorkInfoVo {
    /**
     * 项目ID
     **/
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
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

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

    /**
     * 文件ID
     **/
    private String fileId;

    private String batchId;

    /**
     * 项目成员
     **/
    private String ownerUserId;

    /**
     * 项目成员2
     **/
    private List<SimpleUser> ownerUser;

    /**
     * 是否收藏 0未收藏 1已收藏
     **/
    private Integer collect;

    /**
     * 排序
     **/
    private Integer orderNum;

    /**
     * 权限列表
     **/
    private JSONObject authList;

    private JSONObject permission;

}
