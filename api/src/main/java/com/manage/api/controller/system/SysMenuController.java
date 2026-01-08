package com.manage.api.controller.system;

import com.manage.common.domain.Result;
import com.manage.common.domain.entity.SysMenu;
import com.manage.common.domain.vo.RouteVo;
import com.manage.common.utils.StrUtil;
import com.manage.persistence.service.impl.SysMenuService;
import com.manage.persistence.service.impl.SysRoleMenuService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * @author lizb
 * 菜单接口
 */
@RestController
@RequestMapping("/api/menu")
@Validated
@Tag(name = "菜单接口", description = "用于管理菜单")
public class SysMenuController {

    @Autowired
    private SysMenuService sysMenuService;
    @Autowired
    private SysRoleMenuService sysRoleMenuService;

    /**
     * 获取菜单树（用于菜单的列表页面）
     */
    @GetMapping("/getAllMenuTree")
    @PreAuthorize("@pcs.hasPermission('system:menu:index')")
    @Operation(summary = "获取菜单树")
    public Result<List<SysMenu>> getAllMenuTree(SysMenu sysMenu) {
        List<SysMenu> list = sysMenuService.listAllMenu(sysMenu);
        List<SysMenu> menuTree = sysMenuService.buildTree(list, 0L);
        return Result.success(menuTree);
    }

    /**
     * 获取路由树（用于前端路由渲染）
     */
    @GetMapping("/getRoutesTree")
    @Operation(summary = "获取路由树")
    public Result<List<RouteVo>> getRoutesTree(SysMenu sysMenu) {
        List<RouteVo> list = sysMenuService.getRoutes();
        List<RouteVo> menuTree = sysMenuService.buildRouteTree(list, 0L);
        return Result.success(menuTree);
    }

    /**
     * 根据ID获取菜单详情
     */
    @GetMapping("/getById")
    @Operation(summary = "根据Id获取菜单详情")
    @PreAuthorize("@pcs.hasPermission('system:menu:index')")
    public Result<SysMenu> getById(@RequestParam Long menuId) {
        SysMenu menu = sysMenuService.getById(menuId);
        return Result.success(menu);
    }

    /**
     * 新增菜单
     */
    @PostMapping("/add")
    @PreAuthorize("@pcs.hasPermission('system:menu:index')")
    @Operation(summary = "新增菜单")
    public Result saveMenu(@Validated @RequestBody SysMenu sysMenu) {
        if(!sysMenuService.canAdd(sysMenu)) {
            return Result.fail("新增菜单【" + sysMenu.getMenuName() + "】失败，菜单编码已存在");
        }
        sysMenu.setMenuCode(StrUtil.capitalize(sysMenu.getPath()));
        sysMenuService.save(sysMenu);
        return Result.success();
    }

    /**
     * 修改菜单
     */
    @PostMapping("/edit")
    @PreAuthorize("@pcs.hasPermission('system:menu:index')")
    @Operation(summary = "修改菜单")
    public Result updateMenu(@RequestBody SysMenu sysMenu) {
        if(!sysMenuService.canUpdate(sysMenu)) {
            return Result.fail("修改菜单【" + sysMenu.getMenuName() + "】失败，菜单编码已存在");
        }
        sysMenu.setMenuCode(StrUtil.capitalize(sysMenu.getPath()));
        sysMenuService.updateById(sysMenu);
        return Result.success();
    }

    /**
     * 删除菜单
     */
    @DeleteMapping("/delete")
    @PreAuthorize("@pcs.hasPermission('system:menu:index')")
    @Operation(summary = "删除菜单")
    public Result deleteMenu(@RequestParam Long menuId) {
        boolean hasChildren = sysMenuService.hasChildren(menuId);
        if (hasChildren) {
            return Result.fail("存在子菜单，无法删除");
        } else if (sysRoleMenuService.isMenuInUse(menuId)) {
            return Result.fail("菜单已在角色中分配，无法删除");
        }
        sysMenuService.removeById(menuId);
        return Result.success();
    }
}