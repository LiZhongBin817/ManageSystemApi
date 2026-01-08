package com.manage.framework.web.controller;

import com.manage.common.domain.entity.SysLoginLog;
import com.manage.common.domain.enums.ResultCode;
import com.manage.common.domain.vo.PageVo;
import com.manage.common.utils.SecurityUtil;
import com.manage.persistence.service.impl.SysLoginLogService;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
 * controller父类
 */
public class BaseController {
    
    @Autowired
    private SysLoginLogService sysLoginLogService;

    protected void recordLog(String msg) {
        String username = SecurityUtil.getAuthentication().getName();
        SysLoginLog sysLoginLog = new SysLoginLog();
        sysLoginLog.setUsername(username);
        sysLoginLog.setMsg(msg);
        sysLoginLogService.recordLogin(sysLoginLog);
    }

    protected PageVo getPageData(List<?> list, long total) {
        PageVo pageVo = new PageVo();
        pageVo.setCode(ResultCode.SUCCESS.getCode());
        pageVo.setMsg("查询成功");
        pageVo.setRows(list);
        pageVo.setTotal(total);
        return pageVo;
    }

}
