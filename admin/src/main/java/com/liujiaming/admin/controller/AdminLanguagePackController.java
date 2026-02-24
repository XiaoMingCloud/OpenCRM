package com.liujiaming.admin.controller;

import com.alibaba.fastjson.JSONObject;
import com.liujiaming.admin.entity.BO.AdminLanguagePackBO;
import com.liujiaming.admin.entity.VO.AdminLanguagePackVO;
import com.liujiaming.admin.entity.VO.AdminUserVO;
import com.liujiaming.admin.service.IAdminLanguagePackService;
import com.liujiaming.core.common.R;
import com.liujiaming.core.common.Result;
import com.liujiaming.core.entity.BasePage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;

/**
 * 语言包表 前端控制器
 *
 * @author liujiaming
 * @since 2024-12-01
 */

/** 语言包相关接口 **/
@RestController
@RequestMapping("/adminLanguagePack")
public class AdminLanguagePackController {

    @Autowired
    private IAdminLanguagePackService iAdminLanguagePackService;

    /**
     * 分页查询语言包列表
     **/
    @PostMapping("/queryLanguagePackList")
    public Result<BasePage<AdminLanguagePackVO>> queryLanguagePackList(@RequestBody AdminLanguagePackBO adminLanguagePackBO) {
        return R.ok(iAdminLanguagePackService.queryLanguagePackList(adminLanguagePackBO, 0));
    }

    /**
     * 新增或编辑语言包
     **/
    @PostMapping("/addOrUpdateLanguagePack")
    public Result<BasePage<AdminUserVO>> addOrUpdateLanguagePack(@RequestParam("file") MultipartFile file, @RequestParam("languagePackName") String languagePackName, @RequestParam(name = "languagePackId", required = false) Integer languagePackId) {
        AdminLanguagePackBO adminLanguagePackBO = new AdminLanguagePackBO();
        adminLanguagePackBO.setLanguagePackName(languagePackName);
        adminLanguagePackBO.setLanguagePackId(languagePackId);
        return iAdminLanguagePackService.addOrUpdateLanguagePack(file, adminLanguagePackBO);
    }

    @PostMapping("/deleteLanguagePackById")
    /** 删除语言包 **/
    public Result deleteLanguagePackById(@RequestParam("languagePackId") Integer id) {
        iAdminLanguagePackService.deleteLanguagePackById(id);
        return R.ok();
    }

    /** 导出语言包 **/
    @PostMapping("/exportLanguagePackById")
    public void exportLanguagePackById(@RequestParam("languagePackId") Integer id, HttpServletResponse response) {

        iAdminLanguagePackService.exportLanguagePackById(id, response);
    }

    @PostMapping("/queryLanguagePackContextById")
    /** 查询语言包字段信息 **/
    public Result queryLanguagePackContextById(@RequestParam("languagePackId") Integer id) {
        return R.ok(iAdminLanguagePackService.queryLanguagePackContextById(id));
    }

    /** 导出模板 **/
    @PostMapping("/downloadExcel")
    public void downloadExcel(HttpServletResponse response) {
        iAdminLanguagePackService.downloadExcel(response);
    }

    /**
     * 编辑语言包名称
     **/
    @PostMapping("/updateLanguagePackNameById")
    public Result updateLanguagePackNameById(@RequestBody AdminLanguagePackBO adminLanguagePackBO) {
        iAdminLanguagePackService.updateLanguagePackNameById(adminLanguagePackBO);
        return Result.ok();
    }

    /**
     * 修改默认语言包配置
     **/
    @PostMapping("/setDeflautLanguagePackSetting")
    public Result setDeflautLanguagePackSetting(@RequestParam("languagePackId") Integer id) {
        iAdminLanguagePackService.setDeflautLanguagePackSetting(id, 0);
        return R.ok();
    }

    /**
     * 查询系统默认语言
     **/
    @PostMapping("/queryDeflautLanguagePackSetting")
    public JSONObject queryDeflautLanguagePackSetting() {
        return iAdminLanguagePackService.queryDeflautLanguagePackSetting(0);
    }
}

