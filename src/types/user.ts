
export interface User {
  id: string
  username: string
  password?: string
  realName: string
  email: string
  phone: string
  departmentId: string
  departmentName: string
  roleIds: string[]
  roleNames: string[]
  avatar: string
  status: 0 | 1
  createdAt: string
}

export interface Register {
  username: string
  password: string
  email: string
}