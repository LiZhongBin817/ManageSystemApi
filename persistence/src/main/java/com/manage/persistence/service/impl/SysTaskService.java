package com.manage.persistence.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.manage.common.domain.entity.SysTask;
import com.manage.persistence.mapper.SysTaskMapper;

import org.springframework.stereotype.Service;

/**
 * @author lizb
 * 任务Service
 */
@Service
public class SysTaskService extends ServiceImpl<SysTaskMapper, SysTask> {
}
