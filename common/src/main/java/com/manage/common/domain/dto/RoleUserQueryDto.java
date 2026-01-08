package com.manage.common.domain.dto;

import lombok.Data;

/**
 * @author lizb
 * 角色用户查询参数
 */
@Data
public class RoleUserQueryDto {
    private Long roleId;
    private String username;
    private String nickname;

}
