package com.manage.persistence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.manage.common.domain.entity.SysUser;

/**
 * @author lizb
 * 系统用户Mapper
 */
public interface SysUserMapper extends BaseMapper<SysUser> {

    public SysUser selectUserById(Long userId);

    public SysUser selectUserByUsername(String userName);

}
    