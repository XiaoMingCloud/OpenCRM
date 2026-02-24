package com.liujiaming.hrm.entity.VO;

import com.liujiaming.hrm.entity.PO.HrmEmployeeCertificate;
import com.liujiaming.hrm.entity.PO.HrmEmployeeEducationExperience;
import com.liujiaming.hrm.entity.PO.HrmEmployeeTrainingExperience;
import com.liujiaming.hrm.entity.PO.HrmEmployeeWorkExperience;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
/** 员工个人信息 **/
public class PersonalInformationVO {

    /**
     * 个人基本信息
     **/
    private List<InformationFieldVO> information;

    /**
     * 通讯信息
     **/
    private List<InformationFieldVO> communicationInformation;

    /**
     * 教育经历
     **/
    private List<HrmEmployeeEducationExperience> educationExperienceList;

    /**
     * 工作经历
     **/
    private List<HrmEmployeeWorkExperience> workExperienceList;

    /**
     * 证书
     **/
    private List<HrmEmployeeCertificate> certificateList;

    /**
     * 联系人
     **/
    private List<Map<String, Object>> hrmEmployeeContacts;

    /**
     * 培训经历
     **/
    private List<HrmEmployeeTrainingExperience> trainingExperienceList;

}
