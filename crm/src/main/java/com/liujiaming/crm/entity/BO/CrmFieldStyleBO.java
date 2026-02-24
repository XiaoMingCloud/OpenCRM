package com.liujiaming.crm.entity.BO;

import lombok.Data;
import lombok.ToString;

/**
 * @author liujiaming
 * 字段宽度BO
 */
@Data
@ToString
/** CrmFieldStyle字段宽度对象 **/
public class CrmFieldStyleBO {
    /**
     * 主键ID
     **/
    private Integer id;
    /**
     * 宽度
     **/
    private Integer width;
    /**
     * label
     **/
    private Integer label;
    /**
     * 公海id
     **/
    private Integer poolId;
    private String field;
}
