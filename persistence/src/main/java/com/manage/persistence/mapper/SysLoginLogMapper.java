package com.manage.persistence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.manage.common.domain.entity.SysLoginLog;

/**
 * @author lizb
 * 登录日志Mapper
 */
public interface SysLoginLogMapper extends BaseMapper<SysLoginLog> {

    public void deleteAll();

}
