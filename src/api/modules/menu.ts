import request from '@/utils/request';
import type { Menus } from '@/types/menu';

// 获取菜单列表
export const getMenuList = () => {
    return request<Menus[]>({
        url: './mock/menus.json',
        method: 'get',
    });
};
