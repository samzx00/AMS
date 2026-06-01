import { usePermissStore } from '@/store/permiss';

// 检查当前用户是否有指定权限
export function hasPermission(permissKey: string): boolean {
    const store = usePermissStore();
    return store.key.includes(permissKey);
}

// 检查当前用户是否有任一权限
export function hasAnyPermission(keys: string[]): boolean {
    const store = usePermissStore();
    return keys.some((k) => store.key.includes(k));
}

// 检查当前用户是否是指定角色
export function hasRole(role: string): boolean {
    const store = usePermissStore();
    return store.role === role;
}
