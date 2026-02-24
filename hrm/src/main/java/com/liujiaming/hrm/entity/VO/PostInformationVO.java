package com.liujiaming.hrm.entity.VO;

import com.liujiaming.hrm.entity.PO.HrmEmployeeQuitInfo;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class PostInformationVO {

    /**
     * 岗位基本信息
     **/
    private List<InformationFieldVO> information;

    /**
     * 离职信息
     **/
    private HrmEmployeeQuitInfo employeeQuitInfo;
}
