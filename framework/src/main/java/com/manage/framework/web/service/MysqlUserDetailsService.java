package com.manage.framework.web.service;

import com.manage.common.constant.Constant;
import com.manage.common.domain.entity.SysRole;
import com.manage.common.domain.entity.SysUser;
import com.manage.common.domain.vo.LoginUser;
import com.manage.common.exception.BusinessException;
import com.manage.common.utils.ObjUtil;
import com.manage.common.utils.SecurityUtil;
import com.manage.persistence.service.impl.SysMenuService;
import com.manage.persistence.service.impl.SysUserService;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @author lizb
 * 自定义用户查询
 */
@Service
@Slf4j
public class MysqlUserDetailsService implements UserDetailsService {

    @Autowired
    private SysUserService sysUserService;
    @Autowired
    private SysMenuService sysMenuService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        SysUser sysUser = sysUserService.getUserByUsername(username);
        if (ObjUtil.isNull(sysUser)) {
            log.info("登录用户：{} 不存在.", username);
            throw new BusinessException("用户不存在");
        }
        List<String> roleCodeList = sysUser.getRoles().stream().map(SysRole::getRoleCode).toList();
        Set<Long> roleIdSet = sysUser.getRoles().stream().map(SysRole::getRoleId).collect(Collectors.toSet());
        Set<String> permissionList;
        if (SecurityUtil.isAdmin(sysUser.getUserId())) {
            permissionList = new HashSet<String>(Set.of(Constant.ADMIN_PERMISSION));
        } else {
            permissionList = sysMenuService.getPermissionsByRole(roleIdSet);
        }
        return new LoginUser(
                sysUser.getUserId(),
                sysUser.getUsername(),
                sysUser.getPassword(),
                roleCodeList,
                permissionList
        );
    }
}