// 资产状态枚举
export type AssetStatus = 'in_use' | 'idle' | 'repairing' | 'scrapped' | 'transferred'

// 资产状态映射
export const AssetStatusMap: Record<AssetStatus, string> = {
  in_use: '在用',
  idle: '闲置',
  repairing: '维修中',
  scrapped: '已报废',
  transferred: '已调拨',
}

// 资产状态颜色映射（Element Plus tag type）
export const AssetStatusTagType: Record<AssetStatus, string> = {
  in_use: 'success',
  idle: 'warning',
  repairing: 'danger',
  scrapped: 'info',
  transferred: '',
}

// 资产台账记录
export interface Asset {
  id: string // 资产编号，如 AST-20260529-0001
  name: string // 资产名称
  categoryId: string // 分类ID
  categoryName: string // 分类名称
  model: string // 规格型号
  brand: string // 品牌
  serialNumber: string // 序列号
  unitPrice: number // 单价
  quantity: number // 数量
  status: AssetStatus // 资产状态
  location: string // 存放位置
  departmentId: string // 所属部门ID
  departmentName: string // 所属部门
  custodianId: string // 保管人ID
  custodianName: string // 保管人
  purchaseDate: string // 购置日期
  warrantyExpiry: string // 质保到期日
  remark: string // 备注
  createdAt: string
  updatedAt: string
}

// 资产分类（树形结构）
export interface AssetCategory {
  id: string
  name: string
  parentId: string | null
  sort: number
  children?: AssetCategory[]
}

// 资产查询参数
export interface AssetQuery {
  keyword?: string
  categoryId?: string
  status?: AssetStatus | ''
  departmentId?: string
  page: number
  pageSize: number
}

// 资产表单数据
export interface AssetForm {
  name: string
  categoryId: string
  model: string
  brand: string
  serialNumber: string
  unitPrice: number
  quantity: number
  status: AssetStatus
  location: string
  departmentId: string
  custodianId: string
  purchaseDate: string
  warrantyExpiry: string
  remark: string
}
