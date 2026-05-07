package com.liujiaming.crm.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * 通话记录表
 *
 * @author liujiaming
 * @date 2024/8/27
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_call_record")
/** CallRecord对象 **/
public class CallRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "call_record_id", type = IdType.AUTO)
    private Integer callRecordId;

    /**
     * 电话号码
     **/
    private String number;

    /**
     * 开始振铃时间
     **/
    private Date startTime;

    /**
     * 接通时间
     **/
    private Date answerTime;

    /**
     * 结束时间
     **/
    private Date endTime;

    /**
     * 通话时长(秒)
     **/
    private Integer talkTime;

    /**
     * 摘机时长
     **/
    private Integer dialTime;

    /**
     * 通话状态 (0未振铃，1未接通，2接通，3呼入未接通)
     **/
    private Integer state;

    /**
     * 通话类型 (0呼出，1呼入)
     **/
    private Integer type;

    /**
     * 关联模块 leads，customer，contacts
     **/
    private String model;

    /**
     * 关联模块ID
     **/
    private Integer modelId;

    /**
     * 录音文件路径
     **/
    private String filePath;

    /**
     * 录音文件大小
     **/
    private Integer size;

    /**
     * 文件名称
     **/
    private String fileName;

    /**
     * 0：CRM服务器; 1：上传至阿里云
     **/
    private Integer callUpload;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 修改时间
     **/
    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;

    /**
     * 创建人ID
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 负责人ID
     **/
    private Long ownerUserId;

    /**
     * 批次
     **/
    private String batchId;
}
