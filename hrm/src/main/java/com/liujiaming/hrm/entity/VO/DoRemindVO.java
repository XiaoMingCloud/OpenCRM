package com.liujiaming.hrm.entity.VO;

import lombok.Getter;
import lombok.Setter;


/**
 * 待办提醒VO
 */
@Getter
@Setter
public class DoRemindVO {

    /**
     * 待审核薪资
     **/
    private Integer toSalaryExamine;
    /**
     * 待离职
     **/
    private Integer toLeave;
    /**
     * 合同到期
     **/
    private Integer toExpireContract;
    /**
     * 待转正
     **/
    private Integer toCorrect;
    /**
     * 待入职
     **/
    private Integer toIn;
    /**
     * 生日
     **/
    private Integer toBirthday;

}
