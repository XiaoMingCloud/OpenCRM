package com.liujiaming.crm.entity.BO;

import com.liujiaming.crm.entity.PO.CrmFieldSort;
import lombok.Data;
import lombok.ToString;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author liujiaming
 */
@Data
@ToString
/** CrmFieldSort字段调整对象 **/
public class CrmFieldSortBO {

    /**
     * 不隐藏的字段
     **/
    private List<CrmFieldSort> noHideFields;

    /**
     * 隐藏的字段
     **/
    private List<CrmFieldSort> hideFields;

    @NotNull
    /** label **/
    private Integer label;
}
