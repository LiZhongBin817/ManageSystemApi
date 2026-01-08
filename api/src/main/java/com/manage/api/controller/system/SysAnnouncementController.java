package com.manage.api.controller.system;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.manage.common.domain.Result;
import com.manage.common.domain.entity.SysAnnouncement;
import com.manage.common.domain.enums.StatusEnum;
import com.manage.common.domain.vo.PageVo;
import com.manage.common.utils.DateUtil;
import com.manage.common.utils.StrUtil;
import com.manage.framework.context.PageContext;
import com.manage.framework.web.controller.BaseController;
import com.manage.persistence.service.impl.SysAnnouncementService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author lizb
 * 公告接口
 */
@RestController
@RequestMapping("/api/announcement")
@Tag(name = "公告接口", description = "用于管理公告")
public class SysAnnouncementController extends BaseController {
    @Autowired
    private SysAnnouncementService sysAnnouncementService;

    @GetMapping("/list")
    @Operation(summary = "获取公告列表")
    public Result<List<SysAnnouncement>> list() {
        LambdaQueryWrapper<SysAnnouncement> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SysAnnouncement::getStatus, StatusEnum.ENABLE.getCode());
        queryWrapper.orderByAsc(SysAnnouncement::getAnnouncementId);
        queryWrapper.ge(SysAnnouncement::getCreateTime, DateUtil.yesterday());
        List<SysAnnouncement> announceList = sysAnnouncementService.list(queryWrapper);
        return Result.success(announceList);
    }

    @GetMapping("/page")
    @Operation(summary = "获取公告页面")
    @PreAuthorize("@pcs.hasPermission('system:announcement:index')")
    public PageVo page(SysAnnouncement announcement) {
        Page<SysAnnouncement> page = PageContext.getPage();
        LambdaQueryWrapper<SysAnnouncement> queryWrapper = new LambdaQueryWrapper<>();
        if (StrUtil.hasText(announcement.getTitle())) {
            queryWrapper.like(SysAnnouncement::getTitle, announcement.getTitle());
        }
        IPage<SysAnnouncement> announcePage = sysAnnouncementService.page(page, queryWrapper);
        return getPageData(announcePage.getRecords(), announcePage.getTotal());
    }

    @PostMapping("/add")
    @PreAuthorize("@pcs.hasPermission('system:announcement:index')")
    @Operation(summary = "新增公告")
    public Result<Void> add(@Validated @RequestBody SysAnnouncement announcement) {
        boolean save = sysAnnouncementService.save(announcement);
        if (save) {
            return Result.success();
        } else {
            return Result.fail("新增失败");
        }
    }

    @PostMapping("/edit")
    @PreAuthorize("@pcs.hasPermission('system:announcement:index')")
    @Operation(summary = "修改公告")
    public Result<Void> edit(@Validated @RequestBody SysAnnouncement announcement) {
        boolean save = sysAnnouncementService.updateById(announcement);
        if (save) {
            return Result.success();
        } else {
            return Result.fail("修改失败");
        }
    }

    @GetMapping("/getById")
    @PreAuthorize("@pcs.hasPermission('system:announcement:index')")
    @Operation(summary = "根据Id获取公告")
    public Result<SysAnnouncement> getById(@RequestParam Long announcementId) {
        SysAnnouncement announcement = sysAnnouncementService.getById(announcementId);
        return Result.success(announcement);
    }

    @DeleteMapping("/delete")
    @PreAuthorize("@pcs.hasPermission('system:announcement:index')")
    @Operation(summary = "删除公告")
    public Result<Void> delete(@RequestParam Long announcementId) {
        boolean remove = sysAnnouncementService.removeById(announcementId);
        if (remove) {
            return Result.success();
        } else {
            return Result.fail("删除失败");
        }
    }

}
