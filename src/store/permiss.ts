import { defineStore } from 'pinia';

// 5角色权限映射
// 超级管理员: 所有权限
// 系统管理员: 系统管理 + 个人
// 资产管理员: 资产管理 + 个人
// 部门管理员: 资产台账 + 个人
// 普通员工: 个人
const rolePermissMap: Record<string, string[]> = {
    super_admin: ['dashboard', 'asset', 'asset_list', 'asset_category', 'system', 'system_user', 'system_role', 'system_menu', 'profile'],
    system_admin: ['dashboard', 'system', 'system_user', 'system_role', 'profile'],
    asset_admin: ['dashboard', 'asset', 'asset_list', 'asset_category', 'profile'],
    dept_admin: ['dashboard', 'asset_list', 'profile'],
    employee: ['dashboard', 'profile'],
};

// 默认给 admin 账号超级管理员权限
const adminAllKeys = [
    ...rolePermissMap.super_admin,
    // 加上所有 demo 菜单的权限
    'demo_component', 'demo_form', 'demo_upload', 'demo_carousel', 'demo_calendar',
    'demo_watermark', 'demo_tour', 'demo_steps', 'demo_statistic', 'demo_editor_nest',
    'demo_editor', 'demo_markdown',
    'demo_table', 'demo_basetable', 'demo_table_editor', 'demo_import', 'demo_export',
    'demo_chart', 'demo_schart', 'demo_echarts',
    'demo_icon', 'demo_theme',
    'demo_pages', 'demo_ucenter', 'demo_login', 'demo_register', 'demo_reset_pwd',
    'demo_403', 'demo_404',
];

export const usePermissStore = defineStore('permiss', {
    state: () => {
        const username = localStorage.getItem('vuems_name');
        const role = localStorage.getItem('vuems_role') || '';
        // admin 账号默认拥有全部 demo 权限
        if (username === 'admin' && !role) {
            return {
                key: adminAllKeys,
                role,
            };
        }
        const keys = rolePermissMap[role] || rolePermissMap.employee;
        return {
            key: keys as string[],
            role,
        };
    },
    actions: {
        handleSet(val: string[]) {
            this.key = val;
        },
        setRole(role: string) {
            this.role = role;
            this.key = rolePermissMap[role] || rolePermissMap.employee;
            localStorage.setItem('vuems_role', role);
        },
    },
});
