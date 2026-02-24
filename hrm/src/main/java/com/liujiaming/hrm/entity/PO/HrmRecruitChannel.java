package com.liujiaming.hrm.entity.PO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 招聘渠道表
 * </p>
 *
 * @author liujiaming
 * @since 2024-06-02
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_hrm_recruit_channel")
/** HrmRecruitChannel对象 **/
public class HrmRecruitChannel implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "channel_id", type = IdType.AUTO)
    private Integer channelId;

    /**
     * 是否系统默认0 否 1 是
     **/
    private Integer isSys;

    /**
     * 状态 0 禁用 1 启用
     **/
    private Integer status;
    /**
     * 招聘渠道名称
     **/
    private String value;


}
