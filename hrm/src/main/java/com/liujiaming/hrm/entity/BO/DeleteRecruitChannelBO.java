package com.liujiaming.hrm.entity.BO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeleteRecruitChannelBO {

    /**
     * 删除的渠道id
     **/
    private Integer deleteChannelId;

    /**
     * 员工变更的渠道id
     **/
    private Integer changeChannelId;
}
