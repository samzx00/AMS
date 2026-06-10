package com.ams.module.menu;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 菜单服务（含平铺→树形转换）
 */
@Service
public class MenuService {

    private final MenuMapper menuMapper;

    public MenuService(MenuMapper menuMapper) {
        this.menuMapper = menuMapper;
    }

    /**
     * 查询菜单树（从平铺数据构建树形结构）
     */
    public List<Menu> getMenuTree() {
        List<Menu> allMenus = menuMapper.findAll();

        // pid → 子菜单列表 分组
        Map<String, List<Menu>> parentToChildren = allMenus.stream()
                .collect(Collectors.groupingBy(m -> m.getPid() == null || m.getPid().isEmpty() ? "0" : m.getPid()));

        // 为每个菜单附加子节点
        allMenus.forEach(m -> {
            List<Menu> children = parentToChildren.getOrDefault(m.getId(), Collections.emptyList());
            m.setChildren(children.isEmpty() ? null : children);
        });

        // 返回顶级菜单（pid="0"）
        return allMenus.stream()
                .filter(m -> "0".equals(m.getPid()) || m.getPid() == null || m.getPid().isEmpty())
                .collect(Collectors.toList());
    }

    /** 按 ID 查询 */
    public Menu findById(String id) {
        Menu menu = menuMapper.findById(id);
        if (menu == null) {
            throw new IllegalArgumentException("菜单不存在: " + id);
        }
        return menu;
    }

    /** 新增菜单 */
    public Menu create(Menu menu) {
        if (menu.getId() == null || menu.getId().isBlank()) {
            menu.setId("menu-" + UUID.randomUUID().toString().substring(0, 8));
        }
        if (menu.getPid() == null || menu.getPid().isBlank()) {
            menu.setPid("0");
        }
        menuMapper.insert(menu);
        return menu;
    }

    /** 更新菜单 */
    public Menu update(String id, Menu menu) {
        findById(id);
        menu.setId(id);
        menuMapper.update(menu);
        return menu;
    }

    /** 删除菜单 */
    public void delete(String id) {
        findById(id);
        menuMapper.deleteById(id);
    }
}
