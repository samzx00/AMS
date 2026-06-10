import request from '@/utils/request';
import type { Menus } from '@/types/menu';

/** 获取菜单列表 */
export const getMenuList = () => {
    return request<Menus[]>({
        url: '/api/menus',
        method: 'get',
    });
};

/** 按 ID 获取菜单 */
export const getMenuById = (id: string) => {
    return request<Menus>({
        url: `/api/menus/${id}`,
        method: 'get',
    });
};

/** 新增菜单 */
export const createMenu = (data: Partial<Menus>) => {
    return request<Menus>({
        url: '/api/menus',
        method: 'post',
        data,
    });
};

/** 更新菜单 */
export const updateMenu = (id: string, data: Partial<Menus>) => {
    return request<Menus>({
        url: `/api/menus/${id}`,
        method: 'put',
        data,
    });
};

/** 删除菜单 */
export const deleteMenu = (id: string) => {
    return request<{ success: boolean }>({
        url: `/api/menus/${id}`,
        method: 'delete',
    });
};
