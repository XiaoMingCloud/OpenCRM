package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import com.liujiaming.core.feign.crm.entity.SimpleCrmEntity;
import com.liujiaming.core.servlet.upload.FileEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * crm活动表
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-25
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_crm_activity")
/** CrmActivity对象 **/
public class CrmActivity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 活动id
     **/
    @TableId(value = "activity_id", type = IdType.AUTO)
    private Integer activityId;

    /**
     * 活动类型 1 跟进记录 2 创建记录 3 商机阶段变更 4 外勤签到
     **/
    private Integer type;

    /**
     * 跟进类型
     **/
    @NotNull(message = "跟进类型不能为空")
    private String category;

    /**
     * 活动类型 1 线索 2 客户 3 联系人 4 产品 5 商机 6 合同 7回款 8日志 9审批 10日程 11任务 12 发邮件
     **/
    @NotNull(message = "类型不能为空")
    private Integer activityType;

    /**
     * 活动类型Id
     **/
    @NotNull(message = "类型id不能为空")
    private Integer activityTypeId;

    /**
     * 活动内容
     **/
    @NotNull(message = "内容不能为空")
    private String content;

    /**
     * 关联商机
     **/
    private String businessIds;

    /**
     * 关联联系人
     **/
    private String contactsIds;

    /**
     * 下次联系时间
     **/
    private Date nextTime;

    /**
     * 0 删除 1 未删除
     **/
    private Integer status;

    /**
     * 经度
     **/
    private String lng;

    /**
     * 纬度
     **/
    private String lat;

    /**
     * 签到地址
     **/
    private String address;

    /**
     * 创建人id
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 批次id
     **/
    private String batchId;
    /**
     * 昵称
     **/
    @TableField(exist = false)
    private String realname;

    /**
     * 头像
     **/
    @TableField(exist = false)
    private String userImg;

    /**
     * 客户ID
     **/
    @TableField(exist = false)
    private Integer customerId;

    /**
     * 客户名称
     **/
    @TableField(exist = false)
    private String customerName;

    @TableField(exist = false)
    private String activityTypeName;

    @TableField(exist = false)
    private String crmTypeName;

    /**
     * 文件
     **/
    @TableField(exist = false)
    private List<FileEntity> file;
    /**
     * 图片
     **/
    @TableField(exist = false)
    private List<FileEntity> img;

    /**
     * 商机列表
     **/
    @TableField(exist = false)
    private List<SimpleCrmEntity> businessList;

    /**
     * 联系人列表
     **/
    @TableField(exist = false)
    private List<SimpleCrmEntity> contactsList;

    @TableField(exist = false)
    private String createUserName;

    @TableField(exist = false)
    private String contactsNames;

    @TableField(exist = false)
    private String businessNames;
}
