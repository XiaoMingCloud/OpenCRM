package com.liujiaming.crm.controller;

import com.liujiaming.core.common.Result;
import com.liujiaming.core.entity.BasePage;
import com.liujiaming.core.entity.PageEntity;
import com.liujiaming.crm.entity.PO.CrmMarketingForm;
import com.liujiaming.crm.service.ICrmMarketingFormService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author liujiaming
 * @date 2024/12/2
 */
@RestController
@RequestMapping("/crmMarketingForm")
/** 活动表单接口 **/
public class CrmMarketingFormController {

    @Autowired
    private ICrmMarketingFormService crmMarketingFormService;


    @PostMapping("/saveOrUpdate")
    /** 添加或修改表单 **/
    public Result<CrmMarketingForm> saveOrUpdateCrmMarketingForm(@Validated @RequestBody CrmMarketingForm crmMarketingForm) {
        return Result.ok(crmMarketingFormService.saveOrUpdateCrmMarketingForm(crmMarketingForm));
    }

    @PostMapping("/page")
    /** 分页查询表单列表 **/
    public Result<BasePage<CrmMarketingForm>> queryCrmMarketingFormList(@Validated @RequestBody PageEntity pageEntity) {
        return Result.ok(crmMarketingFormService.queryCrmMarketingFormList(pageEntity));
    }

    @PostMapping("/list")
    /** 查询表单列表 **/
    public Result<List<CrmMarketingForm>> queryAllCrmMarketingFormList() {
        return Result.ok(crmMarketingFormService.queryAllCrmMarketingFormList());
    }

    @PostMapping("/delete")
    /** 删除表单 **/
    public Result deleteCrmMarketingForm(@RequestParam("id") Integer id) {
        crmMarketingFormService.deleteCrmMarketingForm(id);
        return Result.ok();
    }

    @PostMapping("/updateStatus")
    /** 修改状态 **/
    public Result deleteCrmMarketingForm(@Validated @RequestBody CrmMarketingForm crmMarketingForm) {
        crmMarketingFormService.updateStatus(crmMarketingForm);
        return Result.ok();
    }

}
