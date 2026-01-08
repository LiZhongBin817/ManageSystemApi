package com.manage.framework.filter;

import com.manage.common.domain.Result;
import com.manage.common.domain.enums.ResultCode;
import com.manage.common.domain.vo.LoginUser;
import com.manage.common.utils.ObjUtil;
import com.manage.common.utils.RequestUtil;
import com.manage.common.utils.ResponseUtil;
import com.manage.common.utils.StrUtil;
import com.manage.framework.web.service.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

/**
 * @author lizb
 * 请求过滤器
 */
@Component
@Slf4j
public class JwtRequestFilter extends OncePerRequestFilter {

    @Autowired
    private JwtService jwtService;
    @Autowired
    private ObjectMapper objectMapper;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String token = RequestUtil.getToken(request);
        if (!StrUtil.hasText(token)) {
            filterChain.doFilter(request, response);
            return;
        }
        try {
            LoginUser loginUser = jwtService.getLoginUser(request);
            if (ObjUtil.isNull(loginUser)) {
                returnErrorResponse(response);
                return;
            }
            jwtService.verifyAndRefreshToken(loginUser);
            UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                    loginUser, null, loginUser.getAuthorities());
            authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            SecurityContextHolder.getContext().setAuthentication(authToken);
        } catch (Exception e) {
            returnErrorResponse(response);
            return;
        }
        filterChain.doFilter(request, response);
    }

    public void returnErrorResponse(HttpServletResponse response) throws IOException {
        Result<Void> res = Result.fail(ResultCode.UNAUTHORIZED.getCode(), "登录状态已失效，请重新登录");
        ResponseUtil.writeJson(response, objectMapper.writeValueAsString(res));
    }

}