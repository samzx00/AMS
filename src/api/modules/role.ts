import request from '@/utils/request';
import type { Role } from '@/types/role';

// 获取角色列表
export const getRoleList = () => {
    return request<Role[]>({
        url: './mock/roles.json',
        method: 'get',
    });
};
