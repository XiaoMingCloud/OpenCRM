package com.liujiaming.hrm.entity.BO;

import com.liujiaming.core.entity.UserInfo;
import lombok.Data;

@Data
/** 上传文件业务对象 **/
public class UploadExcelBO {


    /**
     * 文件路径
     **/
    private String filePath;

    /**
     * 负责人ID
     **/
    private Long ownerUserId;

    /**
     * 重复是否继续
     **/
    private Integer repeatHandling;

    /**
     * messageId
     **/
    private Long messageId;

    private UserInfo userInfo;
}
