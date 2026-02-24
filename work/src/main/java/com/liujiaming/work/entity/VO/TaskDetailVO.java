package com.liujiaming.work.entity.VO;

import com.alibaba.fastjson.JSONObject;
import com.liujiaming.core.feign.admin.entity.SimpleUser;
import com.liujiaming.core.feign.crm.entity.SimpleCrmEntity;
import com.liujiaming.core.servlet.upload.FileEntity;
import com.liujiaming.work.entity.BO.WorkTaskLabelBO;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author liujiaming
 */
@Data
/** 任务详情信息 **/
public class TaskDetailVO {
    /**
     * 任务id
     **/
    private Integer taskId;

    /**
     * 任务名称
     **/
    private String name;

    /**
     * 创建人ID
     **/
    private Long createUserId;

    /**
     * 创建人
     **/
    private SimpleUser createUser;

    /**
     * 负责人ID
     **/
    private Long mainUserId;

    /**
     * 负责人
     **/
    private SimpleUser mainUser;

    /**
     * 团队成员ID
     **/
    private String ownerUserId;

    /**
     * 团队成员
     **/
    private List<SimpleUser> ownerUserList;

    /**
     * 新建时间
     **/
    private Date createTime;

    /**
     * 更新时间
     **/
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
    private Date startTime;

    /**
     * 结束时间
     **/
    private Object stopTime;

    /**
     * 优先级 从大到小 3高 2中 1低 0无
     **/
    private Integer priority;

    /**
     * 项目ID
     **/
    private Integer workId;

    /**
     * 项目名称
     **/
    private String workName;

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


    /**
     * 子任务
     **/
    private List<TaskDetailVO> childTask;

    /**
     * 附件
     **/
    private List<FileEntity> file;

    /**
     * 客户列表
     **/
    private List<SimpleCrmEntity> customerList = new ArrayList<>();

    /**
     * 联系人列表
     **/
    private List<SimpleCrmEntity> contactsList = new ArrayList<>();

    /**
     * 商机列表
     **/
    private List<SimpleCrmEntity> businessList = new ArrayList<>();

    /**
     * 合同列表
     **/
    private List<SimpleCrmEntity> contractList = new ArrayList<>();

    /**
     * 标签列表
     **/
    private List<WorkTaskLabelBO> labelList;

    private JSONObject authList;
}
