package com.liujiaming.hrm.controller;


import com.liujiaming.core.common.Result;
import com.liujiaming.core.entity.BasePage;
import com.liujiaming.hrm.entity.BO.AddInsuranceEmpBO;
import com.liujiaming.hrm.entity.BO.QueryEmpInsuranceMonthBO;
import com.liujiaming.hrm.entity.BO.QueryInsuranceRecordListBO;
import com.liujiaming.hrm.entity.BO.UpdateInsuranceProjectBO;
import com.liujiaming.hrm.entity.PO.HrmInsuranceMonthEmpRecord;
import com.liujiaming.hrm.entity.VO.EmpInsuranceByIdVO;
import com.liujiaming.hrm.entity.VO.QueryEmpInsuranceMonthVO;
import com.liujiaming.hrm.entity.VO.SimpleHrmEmployeeVO;
import com.liujiaming.hrm.service.IHrmInsuranceMonthEmpRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 员工每月社保记录 前端控制器
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-26
 */
@RestController
@RequestMapping("/hrmInsuranceMonthEmpRecord")
/** 社保管理-员工社保 **/
public class HrmInsuranceMonthEmpRecordController {


    @Autowired
    private IHrmInsuranceMonthEmpRecordService monthEmpRecordService;

    @PostMapping("/queryEmpInsuranceMonth")
    /** 查询每月员工社保列表 **/
    public Result<BasePage<QueryEmpInsuranceMonthVO>> queryEmpInsuranceMonth(@RequestBody QueryEmpInsuranceMonthBO queryEmpInsuranceMonthBO) {
        BasePage<QueryEmpInsuranceMonthVO> page = monthEmpRecordService.queryEmpInsuranceMonth(queryEmpInsuranceMonthBO);
        return Result.ok(page);
    }

    @PostMapping("/queryById/{iempRecordId}")
    /** 查询员工社保详情 **/
    public Result<EmpInsuranceByIdVO> queryById(@PathVariable String iempRecordId) {
        EmpInsuranceByIdVO empInsuranceByIdVO = monthEmpRecordService.queryById(iempRecordId);
        return Result.ok(empInsuranceByIdVO);
    }


    @PostMapping("/stop")
    /** 停止参保 **/
    public Result stop(@RequestBody List<Integer> ids) {
        monthEmpRecordService.stop(ids);
        return Result.ok();
    }

    @PostMapping("/updateInsuranceProject")
    /** 修改参保方案项目 **/
    public Result updateInsuranceProject(@RequestBody UpdateInsuranceProjectBO updateInsuranceProjectBO) {
        monthEmpRecordService.updateInsuranceProject(updateInsuranceProjectBO);
        return Result.ok();
    }

    @PostMapping("/batchUpdateInsuranceProject")
    /** 批量修改参保方案项目 **/
    public Result batchUpdateInsuranceProject(@RequestBody UpdateInsuranceProjectBO updateInsuranceProjectBO) {
        monthEmpRecordService.batchUpdateInsuranceProject(updateInsuranceProjectBO);
        return Result.ok();
    }

    @PostMapping("/addInsuranceEmp")
    /** 添加参保人员 **/
    public Result addInsuranceEmp(@RequestBody AddInsuranceEmpBO addInsuranceEmpBO) {
        monthEmpRecordService.addInsuranceEmp(addInsuranceEmpBO);
        return Result.ok();
    }

    @PostMapping("/queryNoInsuranceEmp/{iRecordId}")
    /** 查询本月没有参保人员 **/
    public Result<List<SimpleHrmEmployeeVO>> queryNoInsuranceEmp(@PathVariable Integer iRecordId) {
        List<SimpleHrmEmployeeVO> employeeVOS = monthEmpRecordService.queryNoInsuranceEmp(iRecordId);
        return Result.ok(employeeVOS);
    }

    @PostMapping("/myInsurance")
    /** 我的社保 **/
    public Result<BasePage<HrmInsuranceMonthEmpRecord>> myInsurancePageList(@RequestBody QueryInsuranceRecordListBO recordListBO) {
        BasePage<HrmInsuranceMonthEmpRecord> page = monthEmpRecordService.myInsurancePageList(recordListBO);
        return Result.ok(page);
    }

    @PostMapping("/myInsuranceDetail/{iempRecordId}")
    /** 我的社保详情 **/
    public Result<EmpInsuranceByIdVO> myInsuranceDetail(@PathVariable String iempRecordId) {
        EmpInsuranceByIdVO empInsuranceByIdVO = monthEmpRecordService.queryById(iempRecordId);
        return Result.ok(empInsuranceByIdVO);
    }

}

