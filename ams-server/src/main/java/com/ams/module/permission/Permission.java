package com.ams.module.permission;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 权限实体
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Permission {

    /** 权限ID */
    private String id;

    /** 权限标识码: dashboard/asset_list/system_user 等 */
    private String code;

    /** 权限名称 */
    private String name;
}
