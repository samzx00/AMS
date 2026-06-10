import request from '@/utils/request';
import type { Role } from '@/types/role';

/** 获取角色列表 */
export const getRoleList = () => {
    return request<Role[]>({
        url: '/api/roles',
        method: 'get',
    });
};

/** 按 ID 获取角色 */
export const getRoleById = (id: string) => {
    return request<Role>({
        url: `/api/roles/${id}`,
        method: 'get',
    });
};

/** 新增角色 */
export const createRole = (data: Partial<Role>) => {
    return request<Role>({
        url: '/api/roles',
        method: 'post',
        data,
    });
};

/** 更新角色 */
export const updateRole = (id: string, data: Partial<Role>) => {
    return request<Role>({
        url: `/api/roles/${id}`,
        method: 'put',
        data,
    });
};

/** 删除角色 */
export const deleteRole = (id: string) => {
    return request<{ success: boolean }>({
        url: `/api/roles/${id}`,
        method: 'delete',
    });
};
