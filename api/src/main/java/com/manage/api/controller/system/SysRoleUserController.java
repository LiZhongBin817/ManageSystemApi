package com.manage.api.controller.system;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.manage.common.domain.Result;
import com.manage.common.domain.dto.RoleUserDto;
import com.manage.common.domain.dto.RoleUserQueryDto;
import com.manage.common.domain.entity.SysUser;
import com.manage.common.domain.vo.PageVo;
import com.manage.common.utils.ObjUtil;
import com.manage.common.utils.StrUtil;
import com.manage.framework.context.PageContext;
import com.manage.framework.web.controller.BaseController;
import com.manage.persistence.service.impl.SysRoleUserService;
import com.manage.persistence.service.impl.SysUserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author lizb
 * 角色用户绑定相关接口
 */
@RestController
@RequestMapping("/api/roleUser")
@Validated
@Tag(name = "角色用户接口", description = "用于管理角色用户")
public class SysRoleUserController extends BaseController {
    @Autowired
    private SysUserService sysUserService;
    @Autowired
    private SysRoleUserService sysRoleUserService;

    @GetMapping("/page")
    @PreAuthorize("@pcs.hasPermission('system:role:index')")
    @Operation(summary = "获取角色用户列表")
    public PageVo page(RoleUserQueryDto dto) {
        Page<SysUser> page = PageContext.getPage();
        LambdaQueryWrapper<SysUser> queryWrapper = new LambdaQueryWrapper<>();
        List<Long> userIds = sysRoleUserService.selectUserListByRoleId(dto.getRoleId());
        if (userIds.isEmpty()) {
            return getPageData(List.of(), 0L);
        }
        queryWrapper.in(SysUser::getUserId, userIds);
        if (StrUtil.hasText(dto.getUsername())) {
            queryWrapper.like(SysUser::getUsername, dto.getUsername());
        }
        if (StrUtil.hasText(dto.getNickname())) {
            queryWrapper.like(SysUser::getNickname, dto.getNickname());
        }
        IPage<SysUser> userPage = sysUserService.page(page, queryWrapper);
        userPage.getRecords().forEach(user -> user.setPassword(null));
        return getPageData(userPage.getRecords(), userPage.getTotal());
    }

    @DeleteMapping("/remove")
    @PreAuthorize("@pcs.hasPermission('system:role:index')")
    @Operation(summary = "移除用户")
    public Result<Void> remove(RoleUserDto dto) {
        boolean success = sysRoleUserService.deleteUserRole(dto.getRoleId(), dto.getUserIds());
        return success ? Result.success() : Result.fail("移除用户失败");
    }

    @PostMapping("/appendUsers")
    @PreAuthorize("@pcs.hasPermission('system:role:index')")
    @Operation(summary = "分配用户")
    public Result<Void> appendUsers(@Validated @RequestBody RoleUserDto dto) {
        boolean success = sysRoleUserService.appendUsers(dto.getRoleId(), dto.getUserIds());
        return success ? Result.success() : Result.fail("用户分配失败");
    }

    @GetMapping("/getRoleUsers")
    @PreAuthorize("@pcs.hasPermission('system:role:index')")
    @Operation(summary = "获取角色用户列表")
    public Result<List<Long>> getRoleUsers(@RequestParam @NotNull Long roleId) {
        if (ObjUtil.isNull(roleId)) {
            return Result.fail("角色ID不能为空");
        }
        List<Long> userIds = sysRoleUserService.selectUserListByRoleId(roleId);
        return Result.success(userIds);
    }

    @GetMapping("/unallocatedPage")
    @PreAuthorize("@pcs.hasPermission('system:role:index')")
    @Operation(summary = "获取未分配用户列表")
    public PageVo unallocatedPage(Long roleId) {
        Page<SysUser> page = PageContext.getPage();
        IPage<SysUser> userPage = sysRoleUserService.getUnallocatedPage(page, roleId);
        userPage.getRecords().forEach(temp -> temp.setPassword(null));
        return getPageData(userPage.getRecords(), userPage.getTotal());
    }

}