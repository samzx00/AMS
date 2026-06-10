import request from '@/utils/request';

/** 登录请求参数 */
interface LoginRequest {
    username: string;
    password: string;
}

/** 登录响应 */
interface LoginResponse {
    token: string;
    username: string;
    role: string;
    permissions: string[];
}

/** 用户登录 */
export const login = (data: LoginRequest) => {
    return request<LoginResponse>({
        url: '/api/auth/login',
        method: 'post',
        data,
    });
};
