package com.liujiaming.core.feign.jxc.entity;

import lombok.Data;
import lombok.ToString;

/**
 * <p>
 * 状态返回
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-13
 */
@Data
@ToString
/** JxcState对象 **/
public class JxcState {
    /**
     * 0 删除 1不删除 2 正在审核 3审核完成 4 拒绝 5 撤回
     **/
    private Integer state;
    /**
     * 负责人
     **/
    private Long ownerUserId;
}
