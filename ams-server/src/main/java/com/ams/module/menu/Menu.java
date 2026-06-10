package com.ams.module.menu;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 菜单实体
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Menu {

    /** 菜单ID */
    private String id;

    /** 父菜单ID（"0"=顶级） */
    private String pid;

    /** 图标类名 */
    private String icon;

    /** 路由路径或分组索引 */
    private String index;

    /** 菜单标题 */
    private String title;

    /** 访问所需权限码 */
    private String permiss;

    /** 排序 */
    private Integer sort;

    /**
     * 子菜单列表（非数据库字段，Service 层构建树形时填充）
     */
    private List<Menu> children;
}
