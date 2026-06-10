import request from '@/utils/request';
import type { User } from '@/types/user';

/** 获取用户列表 */
export const getUserList = () => {
    return request<User[]>({
        url: '/api/users',
        method: 'get',
    });
};

/** 按 ID 获取用户 */
export const getUserById = (id: string) => {
    return request<User>({
        url: `/api/users/${id}`,
        method: 'get',
    });
};

/** 新增用户 */
export const createUser = (data: Partial<User>) => {
    return request<User>({
        url: '/api/users',
        method: 'post',
        data,
    });
};

/** 更新用户 */
export const updateUser = (id: string, data: Partial<User>) => {
    return request<User>({
        url: `/api/users/${id}`,
        method: 'put',
        data,
    });
};

/** 删除用户 */
export const deleteUser = (id: string) => {
    return request<{ success: boolean }>({
        url: `/api/users/${id}`,
        method: 'delete',
    });
};
