package com.liujiaming.core.servlet.upload;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 文件操作实体类对象
 *
 * @author liujiaming
 */
@Data
/** 文件对象 **/
public class FileEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 文件ID
     **/
    private String fileId;

    /**
     * 文件类型
     **/
    private String fileType;

    /**
     * 文件名称
     **/
    private String name;

    /**
     * 文件大小
     **/
    private Long size;

    /**
     * 批次ID
     **/
    private String batchId;

    /**
     * url
     **/
    private String url;

    /**
     * 创建时间
     **/
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    private Long createUserId;

    /**
     * 创建人名称
     **/
    private String createUserName;

    /**
     * 来源
     **/
    private String source;

    /**
     * 是否只读
     **/
    private Integer readOnly;

    private String isPublic;

    @JsonIgnore
    private String path;

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
        if ("1".equals(isPublic)) {
            this.url = path;
        } else {
            this.url = "/adminFile/down/" + fileId;
        }
    }
}
