package com.ams.module.role;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 角色管理接口
 */
@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    /** 查询全部角色 */
    @GetMapping
    public List<Role> list() {
        return roleService.findAll();
    }

    /** 按 ID 查询 */
    @GetMapping("/{id}")
    public Role getById(@PathVariable String id) {
        return roleService.findById(id);
    }

    /** 新增角色 */
    @PostMapping
    public Role create(@RequestBody Role role) {
        return roleService.create(role);
    }

    /** 更新角色 */
    @PutMapping("/{id}")
    public Role update(@PathVariable String id, @RequestBody Role role) {
        return roleService.update(id, role);
    }

    /** 删除角色 */
    @DeleteMapping("/{id}")
    public Map<String, Boolean> delete(@PathVariable String id) {
        roleService.delete(id);
        return Map.of("success", true);
    }
}
