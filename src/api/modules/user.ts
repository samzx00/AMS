import request from '@/utils/request';
import type { User } from '@/types/user';

// 获取用户列表
export const getUserList = () => {
    return request<User[]>({
        url: './mock/users.json',
        method: 'get',
    });
};
