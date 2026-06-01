import { createRouter, createWebHashHistory, RouteRecordRaw } from 'vue-router';
import { usePermissStore } from '../store/permiss';
import Home from '../views/home.vue';
import NProgress from 'nprogress';
import 'nprogress/nprogress.css';

const routes: RouteRecordRaw[] = [
    {
        path: '/',
        redirect: '/dashboard',
    },
    {
        path: '/',
        name: 'Home',
        component: Home,
        children: [
            // ========== AMS 资产管理系统路由 ==========
            {
                path: '/dashboard',
                name: 'dashboard',
                meta: { title: '首页概览', noAuth: true },
                component: () => import('../views/dashboard.vue'),
            },
            {
                path: '/asset/list',
                name: 'asset-list',
                meta: { title: '资产台账', permiss: 'asset_list' },
                component: () => import('../views/asset/list.vue'),
            },
            {
                path: '/asset/category',
                name: 'asset-category',
                meta: { title: '资产分类', permiss: 'asset_category' },
                component: () => import('../views/asset/category.vue'),
            },
            {
                path: '/system/user',
                name: 'system-user',
                meta: { title: '用户管理', permiss: 'system_user' },
                component: () => import('../views/system/user.vue'),
            },
            {
                path: '/system/role',
                name: 'system-role',
                meta: { title: '角色管理', permiss: 'system_role' },
                component: () => import('../views/system/role.vue'),
            },
            {
                path: '/system/menu',
                name: 'system-menu',
                meta: { title: '菜单管理', permiss: 'system_menu' },
                component: () => import('../views/system/menu.vue'),
            },
            {
                path: '/profile',
                name: 'profile',
                meta: { title: '个人中心', noAuth: true },
                component: () => import('../views/profile/index.vue'),
            },
            // ========== 原有 demo 路由（开发参考） ==========
            {
                path: '/system-user',
                name: 'demo-system-user',
                meta: { title: '用户管理(old)', permiss: 'demo_system_user' },
                component: () => import('../views/system/user.vue'),
            },
            {
                path: '/system-role',
                name: 'demo-system-role',
                meta: { title: '角色管理(old)', permiss: 'demo_system_role' },
                component: () => import('../views/system/role.vue'),
            },
            {
                path: '/system-menu',
                name: 'demo-system-menu',
                meta: { title: '菜单管理(old)', permiss: 'demo_system_menu' },
                component: () => import('../views/system/menu.vue'),
            },
            {
                path: '/table',
                name: 'basetable',
                meta: { title: '基础表格', permiss: 'demo_basetable' },
                component: () => import('../views/table/basetable.vue'),
            },
            {
                path: '/table-editor',
                name: 'table-editor',
                meta: { title: '可编辑表格', permiss: 'demo_table_editor' },
                component: () => import('../views/table/table-editor.vue'),
            },
            {
                path: '/schart',
                name: 'schart',
                meta: { title: 'schart图表', permiss: 'demo_schart' },
                component: () => import('../views/chart/schart.vue'),
            },
            {
                path: '/echarts',
                name: 'echarts',
                meta: { title: 'echarts图表', permiss: 'demo_echarts' },
                component: () => import('../views/chart/echarts.vue'),
            },
            {
                path: '/icon',
                name: 'icon',
                meta: { title: '图标', permiss: 'demo_icon' },
                component: () => import('../views/pages/icon.vue'),
            },
            {
                path: '/ucenter',
                name: 'ucenter',
                meta: { title: '个人中心', permiss: 'demo_ucenter' },
                component: () => import('../views/pages/ucenter.vue'),
            },
            {
                path: '/editor',
                name: 'editor',
                meta: { title: '富文本编辑器', permiss: 'demo_editor' },
                component: () => import('../views/pages/editor.vue'),
            },
            {
                path: '/markdown',
                name: 'markdown',
                meta: { title: 'markdown编辑器', permiss: 'demo_markdown' },
                component: () => import('../views/pages/markdown.vue'),
            },
            {
                path: '/export',
                name: 'export',
                meta: { title: '导出Excel', permiss: 'demo_export' },
                component: () => import('../views/table/export.vue'),
            },
            {
                path: '/import',
                name: 'import',
                meta: { title: '导入Excel', permiss: 'demo_import' },
                component: () => import('../views/table/import.vue'),
            },
            {
                path: '/theme',
                name: 'theme',
                meta: { title: '主题设置', permiss: 'demo_theme' },
                component: () => import('../views/pages/theme.vue'),
            },
            {
                path: '/calendar',
                name: 'calendar',
                meta: { title: '日历', permiss: 'demo_calendar' },
                component: () => import('../views/element/calendar.vue'),
            },
            {
                path: '/watermark',
                name: 'watermark',
                meta: { title: '水印', permiss: 'demo_watermark' },
                component: () => import('../views/element/watermark.vue'),
            },
            {
                path: '/carousel',
                name: 'carousel',
                meta: { title: '走马灯', permiss: 'demo_carousel' },
                component: () => import('../views/element/carousel.vue'),
            },
            {
                path: '/tour',
                name: 'tour',
                meta: { title: '分步引导', permiss: 'demo_tour' },
                component: () => import('../views/element/tour.vue'),
            },
            {
                path: '/steps',
                name: 'steps',
                meta: { title: '步骤条', permiss: 'demo_steps' },
                component: () => import('../views/element/steps.vue'),
            },
            {
                path: '/form',
                name: 'forms',
                meta: { title: '表单', permiss: 'demo_form' },
                component: () => import('../views/element/form.vue'),
            },
            {
                path: '/upload',
                name: 'upload',
                meta: { title: '上传', permiss: 'demo_upload' },
                component: () => import('../views/element/upload.vue'),
            },
            {
                path: '/statistic',
                name: 'statistic',
                meta: { title: '统计', permiss: 'demo_statistic' },
                component: () => import('../views/element/statistic.vue'),
            },
        ],
    },
    {
        path: '/login',
        meta: { title: '登录', noAuth: true },
        component: () => import('../views/pages/login.vue'),
    },
    {
        path: '/register',
        meta: { title: '注册', noAuth: true },
        component: () => import('../views/pages/register.vue'),
    },
    {
        path: '/reset-pwd',
        meta: { title: '重置密码', noAuth: true },
        component: () => import('../views/pages/reset-pwd.vue'),
    },
    {
        path: '/403',
        meta: { title: '没有权限', noAuth: true },
        component: () => import('../views/pages/403.vue'),
    },
    {
        path: '/404',
        meta: { title: '找不到页面', noAuth: true },
        component: () => import('../views/pages/404.vue'),
    },
    { path: '/:path(.*)', redirect: '/404' },
];

const router = createRouter({
    history: createWebHashHistory(),
    routes,
});

router.beforeEach((to, from, next) => {
    NProgress.start();
    const role = localStorage.getItem('vuems_name');
    const permiss = usePermissStore();

    if (!role && to.meta.noAuth !== true) {
        next('/login');
    } else if (typeof to.meta.permiss === 'string' && !permiss.key.includes(to.meta.permiss)) {
        next('/403');
    } else {
        next();
    }
});

router.afterEach(() => {
    NProgress.done();
});

export default router;
