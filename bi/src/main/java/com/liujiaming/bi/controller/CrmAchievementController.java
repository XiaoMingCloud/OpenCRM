package com.liujiaming.bi.controller;


import com.liujiaming.bi.entity.BO.AchievementBO;
import com.liujiaming.bi.entity.PO.CrmAchievement;
import com.liujiaming.bi.service.ICrmAchievementService;
import com.liujiaming.core.common.Result;
import com.liujiaming.core.common.SubModelType;
import com.liujiaming.core.common.log.BehaviorEnum;
import com.liujiaming.core.common.log.SysLogHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 业绩目标控制器
 *
 * @author liujiaming
 * @since 2024-07-22
 */
@RestController
@RequestMapping("/biAchievement")
public class CrmAchievementController {

    @Autowired
    private ICrmAchievementService achievementService;

    @PostMapping("/queryAchievementList")
    /** 查询业绩目标 **/
    public Result<List<CrmAchievement>> queryAchievementList(AchievementBO crmAchievement) {
        List<CrmAchievement> crmAchievements = achievementService.queryAchievementList(crmAchievement);
        return Result.ok(crmAchievements);
    }

    @PostMapping("/addAchievement")
    /** 保存业绩目标 **/
    @SysLogHandler(applicationName = "admin", subModel = SubModelType.ADMIN_CUSTOMER_MANAGEMENT, behavior = BehaviorEnum.UPDATE, object = "保存业绩目标", detail = "保存业绩目标")
    public Result addAchievement(@RequestBody CrmAchievement crmAchievement) {
        achievementService.addAchievement(crmAchievement);
        return Result.ok();
    }

    @PostMapping("/setAchievement")
    /** 修改业绩目标 **/
    @SysLogHandler(applicationName = "admin", subModel = SubModelType.ADMIN_CUSTOMER_MANAGEMENT, behavior = BehaviorEnum.UPDATE, object = "修改业绩目标", detail = "修改业绩目标")
    public Result setAchievement(@RequestBody List<CrmAchievement> crmAchievement) {
        achievementService.verifyCrmAchievementData(crmAchievement);
        achievementService.updateBatchById(crmAchievement);
        return Result.ok();
    }

    @PostMapping("/deleteAchievement")
    /** 删除业绩目标 **/
    @SysLogHandler(applicationName = "admin", subModel = SubModelType.ADMIN_CUSTOMER_MANAGEMENT, behavior = BehaviorEnum.DELETE, object = "删除业绩目标", detail = "删除业绩目标")
    public Result deleteAchievement(@RequestParam("achievementId") Integer achievementId) {
        CrmAchievement byId = achievementService.getById(achievementId);
        if (byId != null) {
            achievementService.removeById(achievementId);
        }
        return Result.ok();
    }
}

