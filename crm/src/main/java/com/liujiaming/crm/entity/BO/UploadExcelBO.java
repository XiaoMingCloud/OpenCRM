package com.liujiaming.crm.entity.BO;

import com.liujiaming.core.entity.UserInfo;
import com.liujiaming.crm.constant.CrmTypeEnum;
import lombok.Data;

@Data
/** 上传文件业务对象 **/
public class UploadExcelBO {

    /**
     * crm类型
     **/
    private CrmTypeEnum crmTypeEnum;

    /**
     * 文件路径
     **/
    private String filePath;

    /**
     * 公海ID
     **/
    private Integer poolId;

    /**
     * 重复是否继续
     **/
    private Integer repeatHandling;

    /**
     * messageId
     **/
    private Long messageId;

    /**
     * 上传人ID
     **/
    private UserInfo userInfo;
}
