package com.manage.persistence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.manage.common.domain.entity.SysRoleUser;
import com.manage.common.domain.entity.SysUser;

import org.apache.ibatis.annotations.Param;

/**
 * @author lizb
 * 角色用户Mapper
 */
public interface SysRoleUserMapper extends BaseMapper<SysRoleUser> {

    public IPage<SysUser> selectUnallocatedPage(IPage<SysUser> page, @Param("roleId") Long roleId);

}
