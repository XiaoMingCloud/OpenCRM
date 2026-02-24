package com.liujiaming.hrm.controller;


import com.liujiaming.core.common.Result;
import com.liujiaming.hrm.entity.PO.HrmEmployeeContract;
import com.liujiaming.hrm.entity.VO.ContractInformationVO;
import com.liujiaming.hrm.service.IHrmEmployeeContractService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 员工合同 前端控制器
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-12
 */
@RestController
@RequestMapping("/hrmEmployeeContract")
/** 员工管理-员工合同接口 **/
public class HrmEmployeeContractController {

    @Autowired
    private IHrmEmployeeContractService employeeContractService;

    /**
     * 合同信息
     */
    @PostMapping("/contractInformation/{employeeId}")
    /** 合同基本信息 **/
    public Result<List<ContractInformationVO>> contractInformation(@PathVariable("employeeId") Integer employeeId) {
        List<ContractInformationVO> contractInformationVOList = employeeContractService.contractInformation(employeeId);
        return Result.ok(contractInformationVOList);
    }

    @PostMapping("/addContract")
    /** /添加合同 **/
    public Result addContract(@RequestBody HrmEmployeeContract employeeContract) {
        employeeContractService.addOrUpdateContract(employeeContract);
        return Result.ok();
    }

    @PostMapping("/setContract")
    /** /修改合同 **/
    public Result setContract(@RequestBody HrmEmployeeContract employeeContract) {
        employeeContractService.addOrUpdateContract(employeeContract);
        return Result.ok();
    }

    @PostMapping("/deleteContract/{contractId}")
    /** 删除合同 **/
    public Result deleteContract(@PathVariable Integer contractId) {
        employeeContractService.deleteContract(contractId);
        return Result.ok();
    }
}

