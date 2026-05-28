# Managed by ai-harness
> Generated: 2026-04-29T00:28:03Z
> Updated: 2026-05-27 by zhangxin
> Project: 企业资产管理系统 (AMS)

## Codex Global Instructions

# 项目基本信息
## 项目名称
企业资产管理系统 (Asset Management System, AMS)

## 项目目标
实现企业资产从采购、入库、领用、归还、调拨、维修到报废的全生命周期闭环管理，解决传统手工管理中账实不符、流程不规范、效率低下、资产流失等问题，提高资产利用率，降低运营成本。

## 核心功能
1. 资产台账管理：一物一码电子档案，多维度资产分类
2. 资产全生命周期管理：采购、入库、领用、归还、调拨、维修、报废
3. 资产盘点管理：支持扫码盘点、自动生成盘点报告
4. 权限管理：基于 RBAC 的角色权限控制
5. 报表统计：资产价值、闲置率、维修成本等数据分析
6. 系统管理：用户管理、部门管理、字典管理、日志管理

# 技术栈与版本
## 前端技术栈
- 核心框架：Vue 3.4 + TypeScript 5.4
- 构建工具：Vite 5.2
- UI 组件库：Element Plus 2.7
- 状态管理：Pinia 2.1
- 路由：Vue Router 4.3
- HTTP 客户端：Axios 1.7
- CSS 预处理器：SCSS
- 图表库：ECharts 5.5
- 工具库：Lodash-es 4.17
- 代码规范：ESLint + Prettier + Husky + lint-staged

## 后端技术栈（参考）
- 核心框架：Spring Boot 3.2
- 安全认证：Spring Security + JWT
- ORM：MyBatis-Plus 3.5
- 数据库：MySQL 8.0
- 缓存：Redis 7.0
- API 文档：Knife4j 4.3

<!-- # 项目目录结构
ams-frontend/
├── .husky/ # Git hooks 配置
├── .vscode/ # VS Code 配置
├── public/ # 静态资源（直接复制到 dist）
├── src/
│ ├── api/ # API 接口管理
│ │ ├── modules/ # 按业务模块划分接口
│ │ │ ├── asset.ts # 资产相关接口
│ │ │ ├── purchase.ts # 采购相关接口
│ │ │ ├── inventory.ts # 盘点相关接口
│ │ │ ├── system.ts # 系统管理接口
│ │ │ └── report.ts # 报表相关接口
│ │ └── request.ts # Axios 封装
│ ├── assets/ # 静态资源（需要构建处理）
│ │ ├── images/
│ │ └── styles/
│ │ ├── _variables.scss # 全局变量
│ │ ├── _mixins.scss # 混合器
│ │ └── index.scss # 全局样式入口
│ ├── components/ # 公共组件
│ │ ├── common/ # 全局通用组件
│ │ │ ├── SearchForm.vue # 搜索表单组件
│ │ │ ├── ProTable.vue # 高级表格组件
│ │ │ └── StatusTag.vue # 状态标签组件
│ │ └── business/ # 业务通用组件
│ │ ├── AssetCard.vue # 资产卡片组件
│ │ └── CodeScanner.vue # 扫码组件
│ ├── composables/ # 组合式函数
│ │ ├── useTable.ts # 表格通用逻辑
│ │ ├── useForm.ts # 表单通用逻辑
│ │ └── usePermission.ts # 权限通用逻辑
│ ├── directives/ # 自定义指令
│ │ └── permission.ts # 权限指令
│ ├── layouts/ # 布局组件
│ │ ├── BaseLayout.vue # 基础布局
│ │ ├── components/
│ │ │ ├── Sidebar.vue # 侧边栏
│ │ │ ├── Header.vue # 顶部栏
│ │ │ └── Footer.vue # 底部栏
│ │ └── index.ts
│ ├── router/ # 路由配置
│ │ ├── index.ts
│ │ └── modules/ # 按模块划分路由
│ ├── stores/ # Pinia 状态管理
│ │ ├── modules/
│ │ │ ├── user.ts # 用户状态
│ │ │ ├── app.ts # 应用状态
│ │ │ └── permission.ts # 权限状态
│ │ └── index.ts
│ ├── types/ # TypeScript 类型定义
│ │ ├── api.d.ts # API 类型
│ │ ├── asset.d.ts # 资产相关类型
│ │ └── system.d.ts # 系统相关类型
│ ├── utils/ # 工具函数
│ │ ├── request.ts # 请求工具
│ │ ├── auth.ts # 认证工具
│ │ ├── date.ts # 日期工具
│ │ └── storage.ts # 存储工具
│ ├── views/ # 业务页面
│ │ ├── login/ # 登录页面
│ │ ├── asset/ # 资产管理
│ │ │ ├── list.vue # 资产列表
│ │ │ ├── detail.vue # 资产详情
│ │ │ └── components/
│ │ ├── purchase/ # 采购管理
│ │ ├── inventory/ # 盘点管理
│ │ ├── report/ # 报表统计
│ │ └── system/ # 系统管理
│ ├── App.vue
│ └── main.ts
├── .env.development # 开发环境配置
├── .env.production # 生产环境配置
├── .eslintrc.cjs
├── .prettierrc
├── package.json
├── tsconfig.json
└── vite.config.ts
plaintext -->

# 业务规则与规范
## 资产全生命周期管理规则
1. **资产编码规则**：采用"分类编码+流水号"格式，一物一码，终身不变
2. **资产状态**：在用、闲置、维修中、已报废、已调拨
3. **采购流程**：需求申请 → 部门审批 → 采购执行 → 入库验收 → 资产建档
4. **领用流程**：员工申请 → 部门审批 → 资产发放 → 绑定责任人
5. **归还流程**：员工申请 → 资产验收 → 更新状态 → 入库
6. **维修流程**：故障报修 → 维修派单 → 维修执行 → 验收确认
7. **报废流程**：报废申请 → 技术鉴定 → 审批 → 资产处置 → 财务销账
8. **盘点流程**：创建盘点计划 → 分配盘点任务 → 扫码盘点 → 生成盘点报告 → 处理差异

## 权限管理规则
1. 采用 RBAC（基于角色的访问控制）模型
2. 系统角色：超级管理员、系统管理员、资产管理员、部门管理员、普通员工
3. 权限粒度：菜单权限、按钮权限、数据权限
4. 数据权限：普通员工只能查看自己的资产，部门管理员只能查看本部门的资产

## 数据规范
1. 所有日期格式统一为 `YYYY-MM-DD HH:mm:ss`
2. 金额字段保留两位小数，单位为元
3. 所有枚举值必须在字典表中定义
4. 所有删除操作采用逻辑删除，不物理删除数据
5. 所有业务操作必须记录操作人、操作时间和操作内容

