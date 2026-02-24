package com.liujiaming.work.controller;


import com.liujiaming.core.common.R;
import com.liujiaming.core.common.Result;
import com.liujiaming.work.service.IWorkCollectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.NotNull;

/**
 * <p>
 * 项目收藏表 前端控制器
 * </p>
 *
 * @author liujiaming
 * @since 2024-05-15
 */
@RestController
@RequestMapping("/workCollect")
/** 项目收藏 **/
public class WorkCollectController {
    @Autowired
    private IWorkCollectService workCollectService;

    @PostMapping("/collect/{workId}")
    /** 收藏和取消收藏按钮 **/
    public Result collect(@PathVariable @NotNull Integer workId) {
        workCollectService.collect(workId);
        return R.ok();
    }
}

