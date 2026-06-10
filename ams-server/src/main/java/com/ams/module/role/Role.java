package com.ams.module.role;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 角色实体
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Role {

    /** 角色ID */
    private String id;

    /** 角色名称 */
    private String name;

    /** 角色标识码: super_admin/system_admin/asset_admin/dept_admin/employee */
    private String code;

    /** 角色描述 */
    private String description;

    /** 状态: 0=禁用, 1=启用 */
    private Integer status;

    /** 权限码列表 */
    private List<String> permiss;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
}
