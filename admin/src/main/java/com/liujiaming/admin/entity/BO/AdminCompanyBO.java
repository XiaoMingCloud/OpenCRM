package com.liujiaming.admin.entity.BO;

import lombok.Data;
import lombok.ToString;

import javax.validation.constraints.NotEmpty;

/**
 * @author liujiaming
 * BO业务逻辑代码
 */
@Data
@ToString
/** AdminCompany对象 **/
public class AdminCompanyBO {

    /**
     * 企业名称
     **/
    @NotEmpty
    private String companyName;

    /**
     * 企业LOGO
     **/
    private String companyLogo;

//    private String endTime;
//
//    private Integer endDay;
}
