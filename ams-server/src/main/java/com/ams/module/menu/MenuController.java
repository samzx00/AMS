package com.ams.module.menu;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 菜单管理接口
 */
@RestController
@RequestMapping("/api/menus")
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    /** 查询菜单树 */
    @GetMapping
    public List<Menu> getTree() {
        return menuService.getMenuTree();
    }

    /** 按 ID 查询 */
    @GetMapping("/{id}")
    public Menu getById(@PathVariable String id) {
        return menuService.findById(id);
    }

    /** 新增菜单 */
    @PostMapping
    public Menu create(@RequestBody Menu menu) {
        return menuService.create(menu);
    }

    /** 更新菜单 */
    @PutMapping("/{id}")
    public Menu update(@PathVariable String id, @RequestBody Menu menu) {
        return menuService.update(id, menu);
    }

    /** 删除菜单 */
    @DeleteMapping("/{id}")
    public Map<String, Boolean> delete(@PathVariable String id) {
        menuService.delete(id);
        return Map.of("success", true);
    }
}
