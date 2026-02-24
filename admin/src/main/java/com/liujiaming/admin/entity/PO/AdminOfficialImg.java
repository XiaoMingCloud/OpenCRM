package com.liujiaming.admin.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 官网图片
 * </p>
 *
 * @author liujiaming
 * @since 2024-06-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_admin_official_img")
/** AdminOfficialImg对象 **/
public class AdminOfficialImg implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "official_img_id", type = IdType.AUTO)
    private Integer officialImgId;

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
     * 文件路径
     **/
    private String filePath;

    /**
     * 1.官网设置 2.名片海报
     **/
    private Integer type;

    private String name;

    /**
     * 0
     **/
    private Integer tactic;


}
