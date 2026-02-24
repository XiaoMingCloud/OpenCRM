package com.liujiaming.oa.constart.entity.VO;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.liujiaming.core.feign.admin.entity.SimpleUser;
import com.liujiaming.oa.constart.entity.BO.TaskLabelBO;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;
import java.util.List;

/**
 * @author liujiaming
 */
@Data
/** 任务信息 **/
@Accessors(chain = true)
public class TaskInfoVO {

    /**
     * 任务id
     **/
    @TableId(value = "task_id", type = IdType.AUTO)
    private Integer taskId;

    /**
     * 任务名称
     **/
    private String name;

    /**
     * 创建人ID
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 负责人ID
     **/
    private Long mainUserId;

    /**
     * 负责人名称
     **/
    private String mainUserName;

    /**
     * 负责人头像
     **/
    private String mainUserImg;

    /**
     * 团队成员ID
     **/
    private String ownerUserId;

    /**
     * 团队成员名称
     **/
    private String ownerUserName;

    /**
     * 新建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    private Date createTime;

    /**
     * 更新时间
     **/
    @TableField(fill = FieldFill.UPDATE)
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    private Date updateTime;

    /**
     * 完成状态 1正在进行2延期3归档 5结束
     **/
    private Integer status;

    /**
     * 分类id
     **/
    private Integer classId;

    /**
     * 标签 ,号拼接
     **/
    private String labelId;

    /**
     * 描述
     **/
    private String description;

    /**
     * 上级ID
     **/
    private Integer pid;

    /**
     * 开始时间
     **/
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    private Date startTime;

    /**
     * 结束时间
     **/
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    private Date stopTime;

    /**
     * 优先级 从大到小 3高 2中 1低 0无
     **/
    private Integer priority;

    /**
     * 项目ID
     **/
    private Integer workId;

    /**
     * 工作台展示 0收件箱 1今天要做，2下一步要做，3以后要做
     **/
    private Integer isTop;

    /**
     * 是否公开
     **/
    private Integer isOpen;

    /**
     * 排序ID
     **/
    private Integer orderNum;

    /**
     * 排序ID
     **/
    private Integer classOrder;

    /**
     * 我的任务排序ID
     **/
    private Integer topOrderNum;

    /**
     * 归档时间
     **/
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    private Date archiveTime;

    /**
     * 是否删除 0 未删除 1 删除
     **/
    private Integer ishidden;

    /**
     * 删除时间
     **/
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    private Date hiddenTime;

    /**
     * 批次
     **/
    private String batchId;

    /**
     * 1归档
     **/
    private Integer isArchive;


    /**
     * 任务是否到期 0未到期 1已到期
     **/
    private Integer isEnd;

    /**
     * 负责人信息
     **/
    private SimpleUser mainUser;

    /**
     * 标签列表
     **/
    private List<TaskLabelBO> labelList;

    /**
     * 关联的客户id
     **/
    private String customerIds;

    /**
     * 关联的联系人id
     **/
    private String contactsIds;

    /**
     * 关联的商机id
     **/
    private String businessIds;

    /**
     * 关联的合同id
     **/
    private String contractIds;

    /**
     * 关联的业务数
     **/
    private Integer relationCount;

    /**
     * 评论数
     **/
    private Integer commentCount;

    /**
     * 子任务完成数
     **/
    private Integer childWCCount;

    /**
     * 子任务数
     **/
    private Integer childAllCount;

    /**
     * 团队成员
     **/
    private List<SimpleUser> ownerUserList;
}
