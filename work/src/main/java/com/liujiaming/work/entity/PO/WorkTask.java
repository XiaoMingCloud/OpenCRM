package com.liujiaming.work.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.liujiaming.work.entity.VO.TaskInfoVO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 任务表
 * </p>
 *
 * @author liujiaming
 * @since 2024-06-29
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_work_task")
public class WorkTask implements Serializable {

    private static final long serialVersionUID = 1L;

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
     * 团队成员ID
     **/
    private String ownerUserId;

    /**
     * 新建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 更新时间
     **/
    @TableField(fill = FieldFill.UPDATE)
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
     **/  //如果是0表示根任务
    private Integer pid;

    /**
     * 开始时间
     **/
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date startTime;

    /**
     * 结束时间
     **/
    @JsonFormat(pattern = "yyyy-MM-dd")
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
     * 我的任务排序ID
     **/
    private Integer topOrderNum;

    /**
     * 归档时间
     **/
    private Date archiveTime;

    /**
     * 是否删除 0 未删除 1 删除
     **/
    private Integer ishidden;

    /**
     * 删除时间
     **/
    private Date hiddenTime;

    /**
     * 批次
     **/
    private String batchId;

    /**
     * 1归档
     **/
    private Integer isArchive;


    @TableField(exist = false)
    private String customerIds;
    @TableField(exist = false)
    private String contactsIds;
    @TableField(exist = false)
    private String businessIds;
    @TableField(exist = false)
    private String contractIds;

    @TableField(exist = false)
    private List<TaskInfoVO> taskInfoList;


}
