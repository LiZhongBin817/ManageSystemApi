package com.manage.api.controller.monitor;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.manage.common.domain.Result;
import com.manage.common.domain.entity.SysLoginLog;
import com.manage.common.domain.vo.PageVo;
import com.manage.common.utils.StrUtil;
import com.manage.framework.context.PageContext;
import com.manage.framework.web.controller.BaseController;
import com.manage.persistence.service.impl.SysLoginLogService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 登录日志接口
 */
@RestController
@RequestMapping("/api/loginlog")
@Validated
@Tag(name = "登录日志接口", description = "用于管理登录日志")
public class SysLoginLogController extends BaseController {

    @Autowired
    private SysLoginLogService sysLoginLogService;

    @GetMapping("/page")
    @PreAuthorize("@pcs.hasPermission('monitor:loginlog:index')")
    @Operation(summary = "获取登录日志列表")
    public PageVo page(SysLoginLog sysLoginLog) {
        Page<SysLoginLog> page = PageContext.getPage();
        LambdaQueryWrapper<SysLoginLog> queryWrapper = new LambdaQueryWrapper<>();
        if (StrUtil.hasText(sysLoginLog.getUsername())) {
            queryWrapper.like(SysLoginLog::getUsername, sysLoginLog.getUsername());
        }
        if (StrUtil.hasText(sysLoginLog.getMsg())) {
            queryWrapper.like(SysLoginLog::getMsg, sysLoginLog.getMsg());
        }
        IPage<SysLoginLog> logPage = sysLoginLogService.page(page, queryWrapper);
        return getPageData(logPage.getRecords(), logPage.getTotal());
    }

    @DeleteMapping("/clear")
    @PreAuthorize("@pcs.hasPermission('monitor:loginlog:index')")
    @Operation(summary = "清空登录日志")
    public Result<Void> clear() {
        sysLoginLogService.deleteAll();
        return Result.success();
    }

    @DeleteMapping("/delete")
    @PreAuthorize("@pcs.hasPermission('monitor:loginlog:index')")
    @Operation(summary = "删除登录日志")
    public Result<Void> delete(@RequestParam Long logId) {
        boolean remove = sysLoginLogService.removeById(logId);
        if (remove) {
            return Result.success();
        } else {
            return Result.fail("删除失败");
        }
    }
}