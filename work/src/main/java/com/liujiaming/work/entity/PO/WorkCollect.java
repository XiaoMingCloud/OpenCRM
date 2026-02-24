package com.liujiaming.work.entity.PO;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 项目收藏表
 * </p>
 *
 * @author liujiaming
 * @since 2024-06-29
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_work_collect")
public class WorkCollect implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 项目收藏id
     **/
    @TableId(value = "collect_id", type = IdType.AUTO)
    private Integer collectId;

    /**
     * 项目id
     **/
    private Integer workId;

    /**
     * 用户id
     **/
    private Long userId;

    @TableField(fill = FieldFill.INSERT)
    private Date createTime;


}
