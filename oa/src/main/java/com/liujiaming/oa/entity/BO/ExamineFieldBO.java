package com.liujiaming.oa.entity.BO;

import com.liujiaming.oa.entity.PO.OaExamineField;
import lombok.Data;
import lombok.ToString;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 保存字段
 */
@Data
@ToString
/** ExamineField保存对象 **/
public class ExamineFieldBO {

    /**
     * 审批类型id
     **/
    @NotNull
    private Integer categoryId;

    /**
     * ExamineField对象列表
     **/
    private List<OaExamineField> data;
}
