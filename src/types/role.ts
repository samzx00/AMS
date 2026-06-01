
// 角色编码枚举
export type RoleCode = 'super_admin' | 'system_admin' | 'asset_admin' | 'dept_admin' | 'employee'

// 角色编码映射
export const RoleCodeMap: Record<RoleCode, string> = {
  super_admin: '超级管理员',
  system_admin: '系统管理员',
  asset_admin: '资产管理员',
  dept_admin: '部门管理员',
  employee: '普通员工',
}

export interface Role {
  id: string
  name: string
  code: RoleCode | string
  description: string
  status: 0 | 1
  permiss: string[]
  createdAt: string
}