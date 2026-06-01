import { Menus } from '@/types/menu';

export const menuData: Menus[] = [
    // ========== AMS 资产管理系统菜单 ==========
    {
        id: 'dashboard',
        title: '首页概览',
        index: '/dashboard',
        icon: 'Odometer',
    },
    {
        id: 'asset',
        title: '资产管理',
        index: 'asset',
        icon: 'Box',
        children: [
            {
                id: 'asset_list',
                pid: 'asset',
                index: '/asset/list',
                title: '资产台账',
            },
            {
                id: 'asset_category',
                pid: 'asset',
                index: '/asset/category',
                title: '资产分类',
            },
        ],
    },
    {
        id: 'system',
        title: '系统管理',
        index: 'system',
        icon: 'Setting',
        children: [
            {
                id: 'system_user',
                pid: 'system',
                index: '/system/user',
                title: '用户管理',
            },
            {
                id: 'system_role',
                pid: 'system',
                index: '/system/role',
                title: '角色管理',
            },
            {
                id: 'system_menu',
                pid: 'system',
                index: '/system/menu',
                title: '菜单管理',
            },
        ],
    },
    {
        id: 'profile',
        title: '个人中心',
        index: '/profile',
        icon: 'User',
    },
    // ========== 以下为原有 demo 菜单（开发参考） ==========
    {
        id: 'demo_component',
        title: '组件',
        index: 'demo_component',
        icon: 'Calendar',
        children: [
            {
                id: 'demo_form',
                pid: 'demo_component',
                index: '/form',
                title: '表单',
            },
            {
                id: 'demo_upload',
                pid: 'demo_component',
                index: '/upload',
                title: '上传',
            },
            {
                id: 'demo_carousel',
                pid: 'demo_component',
                index: '/carousel',
                title: '走马灯',
            },
            {
                id: 'demo_calendar',
                pid: 'demo_component',
                index: '/calendar',
                title: '日历',
            },
            {
                id: 'demo_watermark',
                pid: 'demo_component',
                index: '/watermark',
                title: '水印',
            },
            {
                id: 'demo_tour',
                pid: 'demo_component',
                index: '/tour',
                title: '分布引导',
            },
            {
                id: 'demo_steps',
                pid: 'demo_component',
                index: '/steps',
                title: '步骤条',
            },
            {
                id: 'demo_statistic',
                pid: 'demo_component',
                index: '/statistic',
                title: '统计',
            },
            {
                id: 'demo_editor_nest',
                pid: 'demo_component',
                index: 'demo_editor_nest',
                title: '三级菜单',
                children: [
                    {
                        id: 'demo_editor',
                        pid: 'demo_editor_nest',
                        index: '/editor',
                        title: '富文本编辑器',
                    },
                    {
                        id: 'demo_markdown',
                        pid: 'demo_editor_nest',
                        index: '/markdown',
                        title: 'markdown编辑器',
                    },
                ],
            },
        ],
    },
    {
        id: 'demo_table',
        title: '表格',
        index: 'demo_table',
        icon: 'Calendar',
        children: [
            {
                id: 'demo_basetable',
                pid: 'demo_table',
                index: '/table',
                title: '基础表格',
            },
            {
                id: 'demo_table_editor',
                pid: 'demo_table',
                index: '/table-editor',
                title: '可编辑表格',
            },
            {
                id: 'demo_import',
                pid: 'demo_table',
                index: '/import',
                title: '导入Excel',
            },
            {
                id: 'demo_export',
                pid: 'demo_table',
                index: '/export',
                title: '导出Excel',
            },
        ],
    },
    {
        id: 'demo_chart',
        icon: 'PieChart',
        index: 'demo_chart',
        title: '图表',
        children: [
            {
                id: 'demo_schart',
                pid: 'demo_chart',
                index: '/schart',
                title: 'schart图表',
            },
            {
                id: 'demo_echarts',
                pid: 'demo_chart',
                index: '/echarts',
                title: 'echarts图表',
            },
        ],
    },
    {
        id: 'demo_icon',
        icon: 'Guide',
        index: '/icon',
        title: '图标',
    },
    {
        id: 'demo_theme',
        icon: 'Brush',
        index: '/theme',
        title: '主题',
    },
    {
        id: 'demo_pages',
        icon: 'DocumentAdd',
        index: 'demo_pages',
        title: '附加页面',
        children: [
            {
                id: 'demo_ucenter',
                pid: 'demo_pages',
                index: '/ucenter',
                title: '个人中心',
            },
            {
                id: 'demo_login',
                pid: 'demo_pages',
                index: '/login',
                title: '登录',
            },
            {
                id: 'demo_register',
                pid: 'demo_pages',
                index: '/register',
                title: '注册',
            },
            {
                id: 'demo_reset_pwd',
                pid: 'demo_pages',
                index: '/reset-pwd',
                title: '重设密码',
            },
            {
                id: 'demo_403',
                pid: 'demo_pages',
                index: '/403',
                title: '403',
            },
            {
                id: 'demo_404',
                pid: 'demo_pages',
                index: '/404',
                title: '404',
            },
        ],
    },
];
