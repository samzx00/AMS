-- ============================================
-- AMS 资产管理系统 数据库初始化 DDL
-- 数据库: H2 (MySQL 兼容模式)
-- ============================================

-- 权限表
CREATE TABLE IF NOT EXISTS permissions (
    id          VARCHAR(64)  PRIMARY KEY,
    code        VARCHAR(64)  NOT NULL UNIQUE COMMENT '权限标识码',
    name        VARCHAR(128) NOT NULL COMMENT '权限名称'
);

-- 角色表
CREATE TABLE IF NOT EXISTS roles (
    id          VARCHAR(64)  PRIMARY KEY,
    name        VARCHAR(64)  NOT NULL COMMENT '角色名称',
    code        VARCHAR(64)  NOT NULL UNIQUE COMMENT '角色标识码',
    description VARCHAR(256) COMMENT '角色描述',
    status      TINYINT      NOT NULL DEFAULT 1 COMMENT '状态: 0=禁用, 1=启用',
    permiss     TEXT         COMMENT '权限码列表 (JSON数组)',
    created_at  TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 角色-权限关联表
CREATE TABLE IF NOT EXISTS role_permissions (
    role_id       VARCHAR(64) NOT NULL,
    permission_id VARCHAR(64) NOT NULL,
    PRIMARY KEY (role_id, permission_id),
    FOREIGN KEY (role_id)       REFERENCES roles(id)       ON DELETE CASCADE,
    FOREIGN KEY (permission_id) REFERENCES permissions(id) ON DELETE CASCADE
);

-- 用户表
CREATE TABLE IF NOT EXISTS users (
    id              VARCHAR(64)  PRIMARY KEY,
    username        VARCHAR(64)  NOT NULL UNIQUE COMMENT '用户名',
    password        VARCHAR(256) NOT NULL COMMENT '密码 (BCrypt加密)',
    real_name       VARCHAR(64)  NOT NULL COMMENT '真实姓名',
    email           VARCHAR(128) COMMENT '邮箱',
    phone           VARCHAR(32)  COMMENT '手机号',
    department_id   VARCHAR(64)  COMMENT '部门ID',
    department_name VARCHAR(128) COMMENT '部门名称',
    role_ids        TEXT         COMMENT '角色ID列表 (JSON数组)',
    role_names      TEXT         COMMENT '角色名称列表 (JSON数组)',
    avatar          VARCHAR(256) COMMENT '头像URL',
    status          TINYINT      NOT NULL DEFAULT 1 COMMENT '状态: 0=禁用, 1=启用',
    created_at      TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 用户-角色关联表
CREATE TABLE IF NOT EXISTS user_roles (
    user_id VARCHAR(64) NOT NULL,
    role_id VARCHAR(64) NOT NULL,
    PRIMARY KEY (user_id, role_id),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (role_id) REFERENCES roles(id) ON DELETE CASCADE
);

-- 资产分类表
CREATE TABLE IF NOT EXISTS asset_categories (
    id        VARCHAR(64)  PRIMARY KEY,
    name      VARCHAR(128) NOT NULL COMMENT '分类名称',
    parent_id VARCHAR(64)  COMMENT '父分类ID (null=顶级)',
    sort      INT          NOT NULL DEFAULT 0 COMMENT '排序',
    FOREIGN KEY (parent_id) REFERENCES asset_categories(id) ON DELETE SET NULL
);

-- 资产台账表
CREATE TABLE IF NOT EXISTS assets (
    id               VARCHAR(64)    PRIMARY KEY COMMENT '资产编号 (AST-YYYYMMDD-XXXX)',
    name             VARCHAR(256)   NOT NULL COMMENT '资产名称',
    category_id      VARCHAR(64)    NOT NULL COMMENT '分类ID',
    category_name    VARCHAR(256)   NOT NULL COMMENT '分类名称 (冗余)',
    model            VARCHAR(128)   COMMENT '规格型号',
    brand            VARCHAR(128)   COMMENT '品牌',
    serial_number    VARCHAR(128)   COMMENT '序列号',
    unit_price       DECIMAL(12,2)  COMMENT '单价',
    quantity         INT            DEFAULT 1 COMMENT '数量',
    status           VARCHAR(32)    NOT NULL DEFAULT 'idle' COMMENT '状态: in_use/idle/repairing/scrapped/transferred',
    location         VARCHAR(256)   COMMENT '存放位置',
    department_id    VARCHAR(64)    COMMENT '所属部门ID',
    department_name  VARCHAR(128)   COMMENT '部门名称',
    custodian_id     VARCHAR(64)    COMMENT '保管人ID',
    custodian_name   VARCHAR(64)    COMMENT '保管人姓名',
    purchase_date    DATE           COMMENT '购置日期',
    warranty_expiry  DATE           COMMENT '质保到期日',
    remark           VARCHAR(500)   COMMENT '备注',
    created_at       TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at       TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES asset_categories(id)
);

-- 菜单表（pid='0' 表示顶级菜单，不做外键约束）
CREATE TABLE IF NOT EXISTS menus (
    id      VARCHAR(64)  PRIMARY KEY,
    pid     VARCHAR(64)  DEFAULT '0' COMMENT '父菜单ID (0=顶级)',
    icon    VARCHAR(64)  COMMENT '图标类名',
    idx     VARCHAR(128) NOT NULL COMMENT '路由路径或排序索引',
    title   VARCHAR(64)  NOT NULL COMMENT '菜单标题',
    permiss VARCHAR(64)  COMMENT '访问所需权限码',
    sort    INT          NOT NULL DEFAULT 0 COMMENT '排序'
);

-- 索引
CREATE INDEX IF NOT EXISTS idx_assets_status        ON assets(status);
CREATE INDEX IF NOT EXISTS idx_assets_department_id  ON assets(department_id);
CREATE INDEX IF NOT EXISTS idx_assets_custodian_id   ON assets(custodian_id);
CREATE INDEX IF NOT EXISTS idx_assets_category_id    ON assets(category_id);
CREATE INDEX IF NOT EXISTS idx_menus_pid              ON menus(pid);
