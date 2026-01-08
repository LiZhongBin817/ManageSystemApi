package com.manage.api.controller.system;

import com.manage.common.domain.Result;
import com.manage.common.domain.dto.PasswordDto;
import com.manage.common.domain.entity.SysUser;
import com.manage.common.domain.enums.StatusEnum;
import com.manage.common.utils.SecurityUtil;
import com.manage.common.utils.StrUtil;
import com.manage.framework.web.controller.BaseController;
import com.manage.persistence.service.impl.SysRoleUserService;
import com.manage.persistence.service.impl.SysUserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * @author lizb
 * 个人中心接口
 */
@RestController
@RequestMapping("/api/profile")
@Validated
@Tag(name = "个人中心接口", description = "用于管理个人中心")
public class SysProfileController extends BaseController {

    @Autowired
    private SysUserService sysUserService;
    @Autowired
    private SysRoleUserService sysRoleUserService;

    @GetMapping("/getSelf")
    @Operation(summary = "获取个人中心信息")
    public Result<SysUser> getSelf(@RequestParam Long userId) {
        SysUser dbUser = sysUserService.getUserById(userId);
        dbUser.setAdmin(SecurityUtil.isAdmin(userId));
        return Result.success(dbUser);
    }

    @PostMapping("/updatePassword")
    @Operation(summary = "修改密码")
    public Result<Void> updatePassword(@Validated @RequestBody PasswordDto passwordDto) {
        SysUser dbUser = sysUserService.getById(passwordDto.getUserId());
        if (!SecurityUtil.passwordMatch(passwordDto.getOldPassword(), dbUser.getPassword())) {
            return Result.fail("原密码不对");
        }
        dbUser.setPassword(SecurityUtil.bcryptEncode(passwordDto.getNewPassword()));
        boolean save = sysUserService.updateById(dbUser);
        if (save) {
            return Result.success();
        } else {
            return Result.fail("修改失败");
        }
    }

    @PostMapping("/updateSelf")
    @Operation(summary = "修改个人中心信息")
    public Result<Void> updateSelf(@Validated @RequestBody SysUser user) {
        if (SecurityUtil.isAdmin(user.getUserId())) {
            if (StrUtil.hasText(user.getStatus()) &&
                    user.getStatus().equals(StatusEnum.DISABLE.getCode()))
                return Result.fail("禁止禁用管理员");
        }
        user.setPassword(null);
        boolean save = sysUserService.updateById(user);
        if (save) {
            return Result.success();
        } else {
            return Result.fail("修改失败");
        }
    }

}