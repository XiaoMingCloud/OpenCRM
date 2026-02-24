package com.liujiaming.admin.controller;


import cn.hutool.core.util.NumberUtil;
import com.liujiaming.admin.entity.BO.AdminDeleteByBatchIdBO;
import com.liujiaming.admin.entity.BO.RenameFileBO;
import com.liujiaming.admin.service.IAdminFileService;
import com.liujiaming.core.common.ApiExplain;
import com.liujiaming.core.common.Result;
import com.liujiaming.core.servlet.LoginFromCookie;
import com.liujiaming.core.servlet.upload.FileEntity;
import com.liujiaming.core.servlet.upload.UploadEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotNull;
import java.io.IOException;
import java.util.Collection;
import java.util.List;

/**
 * <p>
 * 附件表 前端控制器
 * </p>
 *
 * @author liujiaming
 * @since 2024-04-27
 */
@RestController
@RequestMapping("/adminFile")
/** 文件操作相关接口 **/
public class AdminFileController {

    @Autowired
    private IAdminFileService adminFileService;

    @PostMapping("/upload")
    /** 上传文件 **/
    public Result<UploadEntity> upload(@RequestParam("file")
                                        MultipartFile file,
                                        String batchId,
                                        String type,
                                       @RequestParam(value = "isPublic", required = false) String isPublic) throws IOException {
        UploadEntity entity = adminFileService.upload(file, batchId, type, isPublic);
        return Result.ok(entity);
    }

    @PostMapping("/uploadBySingle")
    /** 上传单个文件 **/
    public Result<UploadEntity> uploadBySingle(@RequestParam("file")
                                                MultipartFile file,
                                                String batchId,
                                                String type,
                                               @RequestParam(value = "isPublic", required = false) String isPublic) throws IOException {

        UploadEntity entity = adminFileService.uploadBySingle(file, batchId, type, isPublic);
        return Result.ok(entity);
    }

    @RequestMapping(value = "/queryFileList/{batchId}", method = RequestMethod.POST)
    /** 通过批次ID查询文件列表 **/
    public Result<List<FileEntity>> queryFileList(@NotNull @PathVariable String batchId) {
        List<FileEntity> entityList = adminFileService.queryFileList(batchId);
        return Result.ok(entityList);
    }

    @RequestMapping(value = "/queryById/{fileId}", method = RequestMethod.POST)
    /** 通过ID查询文件 **/
    public Result<FileEntity> queryById(@NotNull @PathVariable  Long fileId) {
        FileEntity fileEntity = adminFileService.queryById(fileId);
        return Result.ok(fileEntity);
    }

    @RequestMapping(value = "/queryByIds", method = RequestMethod.POST)
    /** 通过ID查询文件 **/
    public Result<List<FileEntity>> queryByIds(@RequestBody Collection<Long> fileIds) {
        List<FileEntity> fileEntitys = adminFileService.queryByIds(fileIds);
        return Result.ok(fileEntitys);
    }

    @RequestMapping(value = "/queryOneByBatchId/{batchId}", method = RequestMethod.POST)
    /** 通过批次ID查询单个文件 **/
    public Result<FileEntity> queryOneByBatchId(@NotNull @PathVariable  String batchId) {
        FileEntity fileEntity = adminFileService.queryOneByBatchId(batchId);
        return Result.ok(fileEntity);
    }

    @RequestMapping(value = "/deleteById/{fileId}", method = RequestMethod.POST)
    /** 通过ID/批次ID删除文件 **/
    public Result deleteById(@NotNull @PathVariable  String fileId) {
        if (NumberUtil.isLong(fileId)) {
            adminFileService.deleteById(Long.parseLong(fileId));
        } else {
            AdminDeleteByBatchIdBO bo = new AdminDeleteByBatchIdBO();
            bo.setBatchId(fileId);
            adminFileService.deleteByBatchId(bo);
        }
        return Result.ok();
    }

    @RequestMapping(value = "/deleteByBatchId", method = RequestMethod.POST)
    /** 通过批次ID和文件类型删除文件 **/
    public Result deleteByBatchId(@RequestBody AdminDeleteByBatchIdBO deleteByBatchIdBO) {
        adminFileService.deleteByBatchId(deleteByBatchIdBO);
        return Result.ok();
    }

    @RequestMapping(value = "/deleteByBatchIds", method = RequestMethod.POST)
    /** 通过批次ID删除文件 **/
    public Result deleteByBatchId(@RequestBody  List<String> batchId) {
        adminFileService.deleteByBatchId(batchId);
        return Result.ok();
    }

    @RequestMapping(value = "/down/{fileId}")
    /** 下载文件接口 **/
    @LoginFromCookie
    public void down(@PathVariable("fileId")  Long fileId, HttpServletResponse response) {
        adminFileService.down(response, fileId);
    }

    @PostMapping(value = "/renameFileById")
    /** 根据ID修改附件名称 **/
    public Result renameFileById(@RequestBody RenameFileBO renameFileBO) {
        adminFileService.renameFileById(renameFileBO);
        return Result.ok();
    }

    @PostMapping(value = "/queryNum")
    @ApiExplain("根据批次ID查询文件数量")
    public Result<Integer> queryNum(@RequestBody List<String> batchId) {
        Integer num = adminFileService.queryNum(batchId);
        return Result.ok(num);
    }

    @PostMapping(value = "/queryFileList")
    @ApiExplain("根据batchId查询文件信息")
    public Result<List<FileEntity>> queryFileList(@RequestBody List<String> batchIdList) {
        List<FileEntity> fileEntities = adminFileService.queryFileList(batchIdList);
        return Result.ok(fileEntities);
    }


    @PostMapping(value = "/copyJxcImg")
    @ApiExplain("copy进销存产品详情图")
    public Result<String> copyJxcImg(@RequestParam(value = "batchId") String batchId) {
        String newBatchId = adminFileService.copyJxcImg(batchId);
        return Result.ok(newBatchId);
    }

    @PostMapping(value = "/saveBatchFileEntity")
    @ApiExplain("批量保存附件(查询附件id,修改batchId)")
    public Result saveBatchFileEntity(@RequestParam(value = "adminFileIdList") List<String> adminFileIdList,
                                      @RequestParam(value = "batchId") String batchId) {
        adminFileService.saveBatchFileEntity(adminFileIdList, batchId);
        return Result.ok();
    }
}

