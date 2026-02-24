package com.liujiaming.crm.entity.BO;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
 * @author Administrator
 */
@Data
@ToString
/** 产品类型 **/
public class CrmProductCategoryBO {
    private Integer categoryId;
    private Integer pid;
    private String name;
    private String label;
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<CrmProductCategoryBO> children;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
        this.label = name;
    }
}
