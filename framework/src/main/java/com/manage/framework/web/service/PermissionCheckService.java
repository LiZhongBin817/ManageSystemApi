package com.manage.framework.web.service;

import org.springframework.stereotype.Service;

import com.manage.common.constant.Constant;
import com.manage.common.domain.vo.LoginUser;
import com.manage.common.utils.CollUtil;
import com.manage.common.utils.ObjUtil;
import com.manage.common.utils.SecurityUtil;
import com.manage.common.utils.StrUtil;

import java.util.Set;

/**
 * @author lizb
 * 自定义权限判断
 */
@Service("pcs")
public class PermissionCheckService {

    public boolean hasPermission(String permission) {
        if (!StrUtil.hasText(permission)) {
            return false;
        }
        LoginUser loginUser = SecurityUtil.getLoginUser();
        if (ObjUtil.isNull(loginUser) || CollUtil.isEmpty(loginUser.getPermissions())) {
            return false;
        }
        return hasPermission(loginUser.getPermissions(), permission);
    }

    private boolean hasPermission(Set<String> permissions, String permission) {
        return permissions.contains(Constant.ADMIN_PERMISSION)
                || permissions.contains(StrUtil.trim(permission));
    }

}
