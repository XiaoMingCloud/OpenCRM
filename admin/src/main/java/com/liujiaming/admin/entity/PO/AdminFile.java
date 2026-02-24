package com.liujiaming.admin.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 附件表
 * </p>
 *
 * @author liujiaming
 * @since 2024-06-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_admin_file")
/** AdminFile对象 **/
public class AdminFile implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "file_id", type = IdType.ASSIGN_ID)
    private Long fileId;

    /**
     * 附件名称
     **/
    private String name;

    /**
     * 附件大小（字节）
     **/
    private Long size;

    /**
     * 创建人ID
     **/
    @TableField(fill = FieldFill.INSERT)
    private Long createUserId;

    /**
     * 创建时间
     **/
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 文件真实路径
     **/
    private String path;

    /**
     * 文件类型,file,img
     **/
    private String fileType;

    /**
     * 1 本地 2 阿里云oss
     **/
    private Integer type;

    /**
     * 来源 0 默认 1 admin 2 crm 3 work 4 oa 5 进销存 6 hrm
     **/
    private Integer source;

    /**
     * 1 公有访问 0 私有访问
     **/
    private Integer isPublic;

    /**
     * 批次id
     **/
    private String batchId;


}
