package com.manage.api.controller.system;

import com.manage.common.domain.Result;
import com.manage.common.domain.dto.LoginDto;
import com.manage.common.domain.entity.SysUser;
import com.manage.common.domain.vo.LoginUser;
import com.manage.common.utils.MessageUtil;
import com.manage.common.utils.SecurityUtil;
import com.manage.framework.web.controller.BaseController;
import com.manage.framework.web.service.AuthService;
import com.manage.framework.web.service.JwtService;
import com.manage.persistence.service.impl.SysUserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * @author lizb
 *         认证接口
 */
@RestController
@RequestMapping("/api/auth")
@Tag(name = "认证接口", description = "用于登录、登出、获取用户信息")
public class AuthController extends BaseController {
    @Autowired
    private SysUserService sysUserService;
    @Autowired
    private JwtService jwtService;
    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "登录")
    public Result<Map> login(HttpServletRequest request, HttpServletResponse response,
            @RequestBody LoginDto loginDto) {
        return authService.validate(loginDto);
    }

    @GetMapping("/getInfo")
    @Operation(summary = "获取用户信息")
    public Result<Map<String, Object>> getInfo(HttpServletRequest request) {
        UserDetails userDetails = (UserDetails) SecurityUtil.getAuthentication().getPrincipal();
        SysUser sysUser = sysUserService.getUserByUsername(userDetails.getUsername());
        Map<String, Object> userMap = new HashMap<>();
        userMap.put("userId", sysUser.getUserId());
        userMap.put("username", sysUser.getUsername());
        userMap.put("nickname", sysUser.getNickname());
        userMap.put("avatar", sysUser.getAvatar());
        return Result.success(userMap);
    }

    @GetMapping("/logout")
    @Operation(summary = "登出")
    public Result<String> logout(HttpServletRequest request) {
        SecurityContextHolder.clearContext();
        LoginUser loginUser = jwtService.getLoginUser(request);
        jwtService.logout(loginUser.getUuid());
        return Result.success(MessageUtil.getI18nMsg("logout.success"));
    }

}