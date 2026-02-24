package com.liujiaming.oa.entity.PO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 日程表
 * </p>
 *
 * @author liujiaming
 * @since 2024-07-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("xiaomingcloud_oa_event_update_record")
/** OaEventUpdateRecord对象 **/
public class OaEventUpdateRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    private Integer eventId;

    /**
     * 标题
     **/
    private Long time;

    /**
     * 1 删除本次 2 修改本次 3 修改本次及以后
     **/
    private Integer status;

    private Integer newEventId;

    private String batchId;


}
