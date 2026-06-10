package com.ams.module.permission;

import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 权限 Mapper
 */
@Mapper
public interface PermissionMapper {

    /** 查询全部权限 */
    @Select("SELECT * FROM permissions ORDER BY code")
    List<Permission> findAll();

    /** 按角色ID查询权限码列表 */
    @Select("""
        SELECT p.code FROM permissions p
        INNER JOIN role_permissions rp ON p.id = rp.permission_id
        WHERE rp.role_id = #{roleId}
    """)
    List<String> findCodesByRoleId(@Param("roleId") String roleId);

    /** 新增权限 */
    @Insert("INSERT INTO permissions (id, code, name) VALUES (#{id}, #{code}, #{name})")
    int insert(Permission permission);

    /** 按 code 查询 */
    @Select("SELECT * FROM permissions WHERE code = #{code}")
    Permission findByCode(@Param("code") String code);
}
