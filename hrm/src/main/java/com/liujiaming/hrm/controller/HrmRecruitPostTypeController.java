package com.liujiaming.hrm.controller;

import com.liujiaming.core.common.Result;
import com.liujiaming.hrm.entity.PO.HrmRecruitPostType;
import com.liujiaming.hrm.service.IHrmRecruitPostTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 职位类型 服务类
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@RequestMapping("/hrmRecruitPostType")
@RestController
/** 招聘管理-职位类型 **/
public class HrmRecruitPostTypeController {


    @Autowired
    private IHrmRecruitPostTypeService recruitPostTypeService;


    @PostMapping("/queryPostType")
    /** 查询职位类型 **/
    public Result<List<HrmRecruitPostType>> queryPostType() {
        List<HrmRecruitPostType> list = recruitPostTypeService.queryPostType();
        return Result.ok(list);
    }

}
