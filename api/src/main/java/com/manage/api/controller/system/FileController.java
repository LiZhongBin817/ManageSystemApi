package com.manage.api.controller.system;

import com.manage.common.domain.Result;
import com.manage.common.domain.dto.FileUploadDto;
import com.manage.common.domain.entity.SysFile;
import com.manage.common.domain.vo.FileVo;
import com.manage.persistence.service.impl.SysFileService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

/**
 * @author lizb
 * 文件接口
 */
@RestController
@RequestMapping("/api/file")
@Tag(name = "文件接口", description = "用于上传、下载文件")
public class FileController {

    @Resource
    private SysFileService sysFileService;

    @PostMapping("/upload")
    @Operation(summary = "上传文件")
    public Result<FileVo> upload(FileUploadDto dto) {
        SysFile sysFile = sysFileService.upload(dto.getFile());
        FileVo fileVo = new FileVo();
        fileVo.setFileId(sysFile.getFileId());
        fileVo.setFileUrl(sysFile.getFileUrl());
        return Result.success(fileVo, "上传成功");
    }

    @GetMapping("/download/{fileId}")
    @Operation(summary = "下载文件")
    public void download(@PathVariable Long fileId, HttpServletResponse response) {
        sysFileService.download(fileId, response);
    }
}
