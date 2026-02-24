package com.liujiaming.admin.entity.BO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RenameFileBO {

    /**
     * 附件id
     **/
    private Long fileId;

    /**
     * 附件名称
     **/
    private String name;
}
