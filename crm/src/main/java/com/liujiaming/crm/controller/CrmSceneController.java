package com.liujiaming.crm.controller;


import com.alibaba.fastjson.JSONObject;
import com.liujiaming.core.common.Result;
import com.liujiaming.crm.constant.CrmTypeEnum;
import com.liujiaming.crm.entity.BO.CrmSceneConfigBO;
import com.liujiaming.crm.entity.PO.CrmScene;
import com.liujiaming.crm.entity.VO.CrmModelFiledVO;
import com.liujiaming.crm.service.ICrmSceneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * <p>
 * 场景 前端控制器
 * </p>
 *
 * @author liujiaming
 * @since 2024-06-06
 */
@RestController
@RequestMapping("/crmScene")
/** 场景模块 **/
public class CrmSceneController {

    @Autowired
    private ICrmSceneService crmSceneService;

    @PostMapping("/queryScene")
    /** 查询场景列表 **/
    public Result<List<CrmScene>> queryScene( @RequestParam("type") Integer type) {
        List<CrmScene> sceneList = crmSceneService.queryScene(CrmTypeEnum.parse(type));
        return Result.ok(sceneList);
    }

    @PostMapping("/queryField")
    /** 查询场景搜索字段 **/
    public Result<List<CrmModelFiledVO>> queryField(@RequestParam("label") Integer label) {
        List<CrmModelFiledVO> filedVOS = crmSceneService.queryField(label);
        return Result.ok(filedVOS);
    }

    @PostMapping("/addScene")
    /** 新增场景 **/
    public Result addScene(@RequestBody @Valid CrmScene adminScene) {
        crmSceneService.addScene(adminScene);
        return Result.ok();
    }

    @PostMapping("/updateScene")
    /** 修改场景 **/
    public Result updateScene(@RequestBody @Valid CrmScene adminScene) {
        crmSceneService.updateScene(adminScene);
        return Result.ok();
    }

    @PostMapping("/setDefaultScene")
    /** 设置默认场景 **/
    public Result setDefaultScene(@RequestParam("sceneId") Integer sceneId) {
        crmSceneService.setDefaultScene(sceneId);
        return Result.ok();
    }

    @PostMapping("/deleteScene")
    /** 删除场景 **/
    public Result deleteScene(@RequestParam("sceneId") Integer sceneId) {
        crmSceneService.deleteScene(sceneId);
        return Result.ok();
    }


    @PostMapping("/querySceneConfig")
    /** 查询场景设置 **/
    public Result<JSONObject> querySceneConfig(@RequestParam("type") Integer type) {
        JSONObject jsonObject = crmSceneService.querySceneConfig(type);
        return Result.ok(jsonObject);
    }


    @PostMapping("/sceneConfig")
    /** 设置场景 **/
    public Result sceneConfig(@RequestBody CrmSceneConfigBO sceneConfig) {
        crmSceneService.sceneConfig(sceneConfig);
        return Result.ok();
    }
}

