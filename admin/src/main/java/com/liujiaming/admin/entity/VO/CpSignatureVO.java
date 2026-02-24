package com.liujiaming.admin.entity.VO;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CpSignatureVO {

    /**
     * 随机字符串
     **/
    private String noncestr;

    /**
     * 时间戳
     **/
    private Long timestamp;

    /**
     * 签名
     **/
    private String signature;

    /**
     * 企业id
     **/
    private String corpid;

    private Long agentId;

}
