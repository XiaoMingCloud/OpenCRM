package com.liujiaming.hrm.entity.VO;

import com.liujiaming.hrm.entity.PO.HrmActionRecord;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class QueryRecordListVO extends HrmActionRecord {

    //    private AdminUser adminUser
    /**
     * 头像
     **/
    private String img;

    /**
     * 真实姓名
     **/
    private String realname;
}
