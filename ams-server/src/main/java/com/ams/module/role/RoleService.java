package com.ams.module.role;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * 角色服务
 */
@Service
public class RoleService {

    private final RoleMapper roleMapper;

    public RoleService(RoleMapper roleMapper) {
        this.roleMapper = roleMapper;
    }

    /** 查询全部角色 */
    public List<Role> findAll() {
        return roleMapper.findAll();
    }

    /** 按 ID 查询 */
    public Role findById(String id) {
        Role role = roleMapper.findById(id);
        if (role == null) {
            throw new IllegalArgumentException("角色不存在: " + id);
        }
        return role;
    }

    /** 新增角色 */
    public Role create(Role role) {
        if (role.getId() == null || role.getId().isBlank()) {
            role.setId("role-" + UUID.randomUUID().toString().substring(0, 8));
        }
        roleMapper.insert(role);
        return role;
    }

    /** 更新角色 */
    public Role update(String id, Role role) {
        findById(id);
        role.setId(id);
        roleMapper.update(role);
        return role;
    }

    /** 删除角色 */
    public void delete(String id) {
        findById(id);
        roleMapper.deleteById(id);
    }
}
