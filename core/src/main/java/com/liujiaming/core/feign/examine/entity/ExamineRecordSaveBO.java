package com.liujiaming.core.feign.examine.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
/** 新增审核记录 **/
@AllArgsConstructor
@NoArgsConstructor
public class ExamineRecordSaveBO {

    /**
     * 对应类型
     **/
    private Integer label;

    /**
     * 对应类型ID
     **/
    private Integer typeId;

    /**
     * 审批记录ID
     **/
    private Integer recordId;


    /**
     * OA专用 审批ID
     **/
    private Integer categoryId;

    /**
     * 数据map
     **/
    private Map<String, Object> dataMap;

    /**
     * 自选成员列表
     **/
    private List<ExamineGeneralBO> optionalList;

    /**
     * 消息标题
     **/
    private String title;

    /**
     * 消息内容
     **/
    private String content;

}
