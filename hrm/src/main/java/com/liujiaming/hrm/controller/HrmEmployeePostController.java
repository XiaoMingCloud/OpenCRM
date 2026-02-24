package com.liujiaming.hrm.controller;


import com.liujiaming.core.common.Result;
import com.liujiaming.hrm.entity.BO.DeleteLeaveInformationBO;
import com.liujiaming.hrm.entity.BO.UpdateInformationBO;
import com.liujiaming.hrm.entity.PO.HrmEmployeeQuitInfo;
import com.liujiaming.hrm.entity.VO.PostInformationVO;
import com.liujiaming.hrm.service.IHrmEmployeePostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 员工岗位 前端控制器
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@RestController
@RequestMapping("/hrmEmployeePost")
/** 员工管理-员工岗位接口 **/
public class HrmEmployeePostController {

    @Autowired
    private IHrmEmployeePostService employeePostService;

    @PostMapping("/postInformation/{employeeId}")
    /** 岗位信息 **/
    public Result<PostInformationVO> postInformation(@PathVariable("employeeId") Integer employeeId) {
        PostInformationVO postInformationVO = employeePostService.postInformation(employeeId);
        return Result.ok(postInformationVO);
    }

    @PostMapping("/updatePostInformation")
    /** 修改岗位信息 **/
    public Result updatePostInformation(@RequestBody UpdateInformationBO updateInformationBO) {
        employeePostService.updatePostInformation(updateInformationBO);
        return Result.ok();
    }


    @PostMapping("/addLeaveInformation")
    /** 办理离职 **/
    public Result addLeaveInformation(@RequestBody HrmEmployeeQuitInfo quitInfo) {
        employeePostService.addOrUpdateLeaveInformation(quitInfo);
        return Result.ok();
    }

    @PostMapping("/setLeaveInformation")
    /** 修改离职信息 **/
    public Result setLeaveInformation(@RequestBody HrmEmployeeQuitInfo quitInfo) {
        employeePostService.addOrUpdateLeaveInformation(quitInfo);
        return Result.ok();
    }

    @PostMapping("/deleteLeaveInformation")
    /** 取消离职 **/
    public Result deleteLeaveInformation(@RequestBody DeleteLeaveInformationBO deleteLeaveInformationBO) {
        employeePostService.deleteLeaveInformation(deleteLeaveInformationBO);
        return Result.ok();
    }

}

