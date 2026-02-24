package com.liujiaming.core.feign.oa.entity;

import com.liujiaming.core.feign.admin.entity.SimpleUser;
import com.liujiaming.core.feign.crm.entity.SimpleCrmEntity;
import com.liujiaming.core.servlet.upload.FileEntity;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Map;

@Getter
@Setter
public class ExamineVO extends OaExamine {

    /**
     * 审批步骤id
     **/
    private Integer examineStepId;
    /**
     * 审批类型标题
     **/
    private String categoryTitle;
    /**
     * 审批类型
     **/
    private Integer type;
    /**
     * 图标
     **/
    private String icon;

    private SimpleUser createUser;

    private String examineName;

    private List<FileEntity> img;

    private List<FileEntity> file;

    private String causeTitle;

    private Map<String, Integer> permission;

    private List<SimpleCrmEntity> customerList;
    private List<SimpleCrmEntity> contactsList;
    private List<SimpleCrmEntity> businessList;
    private List<SimpleCrmEntity> contractList;

    private OaExamineRecord record;

    private List<OaExamineTravel> examineTravelList;
}
