package com.liujiaming.crm.controller;


import cn.hutool.core.util.StrUtil;
import com.liujiaming.core.common.FieldEnum;
import com.liujiaming.core.common.R;
import com.liujiaming.core.common.Result;
import com.liujiaming.core.common.log.BehaviorEnum;
import com.liujiaming.core.common.log.SysLogHandler;
import com.liujiaming.core.entity.BasePage;
import com.liujiaming.core.servlet.upload.FileEntity;
import com.liujiaming.crm.common.CrmModel;
import com.liujiaming.crm.constant.CrmTypeEnum;
import com.liujiaming.crm.entity.BO.CrmBusinessSaveBO;
import com.liujiaming.crm.entity.BO.CrmReceivablesPlanBO;
import com.liujiaming.crm.entity.BO.CrmSearchBO;
import com.liujiaming.crm.entity.BO.CrmUpdateInformationBO;
import com.liujiaming.crm.entity.PO.CrmReceivablesPlan;
import com.liujiaming.crm.entity.VO.CrmModelFiledVO;
import com.liujiaming.crm.service.ICrmReceivablesPlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 回款计划表 前端控制器
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-28
 */
@RestController
@RequestMapping("/crmReceivablesPlan")
/** 回款计划模块接口 **/
public class CrmReceivablesPlanController {

    @Autowired
    private ICrmReceivablesPlanService crmReceivablesPlanService;

    @PostMapping("/add")
    /** 保存数据 **/
    public Result add(@RequestBody CrmBusinessSaveBO crmModel) {
        crmReceivablesPlanService.addOrUpdate(crmModel);
        return R.ok();
    }

    @PostMapping("/batchSave")
    /** 批量保存数据 **/
    public Result batchSave(@RequestBody List<CrmReceivablesPlanBO> receivablesPlans) {
        crmReceivablesPlanService.batchSave(receivablesPlans);
        return R.ok();
    }

    @PostMapping("/queryById/{receivablesPlanId}")
    /** 根据ID查询 **/
    public Result<CrmModel> queryById(@PathVariable("receivablesPlanId")  Integer receivablesPlanId) {
        CrmModel model = crmReceivablesPlanService.queryById(receivablesPlanId);
        return R.ok(model);
    }

    @PostMapping("/queryPageList")
    /** 查询列表页数据 **/
    public Result<BasePage<Map<String, Object>>> queryPageList(@RequestBody CrmSearchBO search) {
        search.setPageType(1);
        BasePage<Map<String, Object>> mapBasePage = crmReceivablesPlanService.queryPageList(search);
        return R.ok(mapBasePage);
    }

    @PostMapping("/update")
    /** 修改数据 **/
    public Result update(@RequestBody CrmBusinessSaveBO crmModel) {
        crmReceivablesPlanService.addOrUpdate(crmModel);
        return R.ok();
    }

    @PostMapping("/information/{id}")
    /** 查询详情页信息 **/
    public Result<List<CrmModelFiledVO>> information(@PathVariable("id")  Integer id) {
        List<CrmModelFiledVO> information = crmReceivablesPlanService.information(id);
        return R.ok(information);
    }

    @PostMapping("/queryFileList")
    /** 查询附件列表 **/
    public Result<List<FileEntity>> queryFileList(@RequestParam("id")  Integer id) {
        List<FileEntity> fileEntities = crmReceivablesPlanService.queryFileList(id);
        return R.ok(fileEntities);
    }

    @PostMapping("/queryByContractAndCustomer")
    /** 查询未被使用的回款计划 **/
    public Result<List<CrmReceivablesPlan>> queryByContractAndCustomer(@RequestBody CrmReceivablesPlanBO crmReceivablesPlanBO) {
        List<CrmReceivablesPlan> crmReceivablesPlans = crmReceivablesPlanService.queryByContractAndCustomer(crmReceivablesPlanBO);
        return R.ok(crmReceivablesPlans);
    }

    @PostMapping("/deleteByIds")
    /** 根据ID删除数据 **/
    public Result deleteByIds( @RequestBody List<Integer> ids) {
        crmReceivablesPlanService.deleteByIds(ids);
        return R.ok();
    }

    @PostMapping("/field")
    /** 查询新增所需字段 **/
    public Result<List> queryField(@RequestParam(value = "type", required = false) String type) {
        if (StrUtil.isNotEmpty(type)) {
            return R.ok(crmReceivablesPlanService.queryField(null));
        }
        return R.ok(crmReceivablesPlanService.queryFormPositionField(null));
    }

    @PostMapping("/batchExportExcel")
    /** 选中导出 **/
    @SysLogHandler(behavior = BehaviorEnum.EXCEL_EXPORT, object = "回款计划导出", detail = "选中导出")
    public void batchExportExcel(@RequestBody  List<Integer> ids, HttpServletResponse response) {
        CrmSearchBO search = new CrmSearchBO();
        search.setPageType(0);
        search.setLabel(CrmTypeEnum.RECEIVABLES.getType());
        CrmSearchBO.Search entity = new CrmSearchBO.Search();
        entity.setFormType(FieldEnum.TEXT.getFormType());
        entity.setSearchEnum(CrmSearchBO.FieldSearchEnum.ID);
        entity.setValues(ids.stream().map(Object::toString).collect(Collectors.toList()));
        search.getSearchList().add(entity);
        search.setPageType(0);
        crmReceivablesPlanService.exportExcel(response, search);
    }

    @PostMapping("/updateInformation")
    /** 基本信息保存修改 **/
    @SysLogHandler(behavior = BehaviorEnum.UPDATE)
    public Result updateInformation(@RequestBody CrmUpdateInformationBO updateInformationBO) {
        crmReceivablesPlanService.updateInformation(updateInformationBO);
        return R.ok();
    }

    @PostMapping("/allExportExcel")
    /** 全部导出 **/
    @SysLogHandler(behavior = BehaviorEnum.EXCEL_EXPORT, object = "回款导出", detail = "全部导出")
    public void allExportExcel(@RequestBody CrmSearchBO search, HttpServletResponse response) {
        search.setPageType(0);
        crmReceivablesPlanService.exportExcel(response, search);
    }

    @PostMapping("/field/{id}")
    /** 查询修改数据所需信息 **/
    public Result<List> queryField(@PathVariable("id")  Integer id, @RequestParam(value = "type", required = false) String type) {
        if (StrUtil.isNotEmpty(type)) {
            return R.ok(crmReceivablesPlanService.queryField(id));
        }
        return R.ok(crmReceivablesPlanService.queryFormPositionField(id));
    }
}

