package com.manage.persistence.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.manage.common.domain.entity.SysMenu;

import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Set;

/**
 * @author lizb
 * 菜单Mapper
 */
public interface SysMenuMapper extends BaseMapper<SysMenu> {

    public Set<String> selectPermissionsByRole(@Param("roleIdSet") Set<Long> roleIdSet);

    public List<SysMenu> selectAllMenu(SysMenu sysMenu);

    public List<SysMenu> selectRoutes();

    public List<SysMenu> selectRoutesByUserId(@Param("userId") Long userId);

}
    