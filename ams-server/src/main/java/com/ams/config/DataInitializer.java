package com.ams.config;

import com.ams.module.asset.Asset;
import com.ams.module.asset.AssetCategory;
import com.ams.module.asset.AssetCategoryMapper;
import com.ams.module.asset.AssetMapper;
import com.ams.module.menu.Menu;
import com.ams.module.menu.MenuMapper;
import com.ams.module.permission.Permission;
import com.ams.module.permission.PermissionMapper;
import com.ams.module.role.Role;
import com.ams.module.role.RoleMapper;
import com.ams.module.user.User;
import com.ams.module.user.UserMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * 数据初始化器：首次启动时插入种子数据
 */
@Component
public class DataInitializer implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final UserMapper userMapper;
    private final RoleMapper roleMapper;
    private final PermissionMapper permissionMapper;
    private final MenuMapper menuMapper;
    private final AssetCategoryMapper categoryMapper;
    private final AssetMapper assetMapper;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserMapper userMapper, RoleMapper roleMapper,
                           PermissionMapper permissionMapper, MenuMapper menuMapper,
                           AssetCategoryMapper categoryMapper, AssetMapper assetMapper,
                           PasswordEncoder passwordEncoder) {
        this.userMapper = userMapper;
        this.roleMapper = roleMapper;
        this.permissionMapper = permissionMapper;
        this.menuMapper = menuMapper;
        this.categoryMapper = categoryMapper;
        this.assetMapper = assetMapper;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (roleMapper.findAll().isEmpty()) {
            log.info("数据库为空，开始插入种子数据...");
            initPermissions();
            initRoles();
            initUsers();
            initMenus();
            initCategories();
            initAssets();
            log.info("种子数据初始化完成");
        } else {
            log.info("数据库已有数据，跳过初始化");
        }
    }

    /** 初始化 9 个权限码 */
    private void initPermissions() {
        String[][] permissions = {
            {"perm-1", "dashboard", "首页概览"},
            {"perm-2", "asset", "资产管理"},
            {"perm-3", "asset_list", "资产台账"},
            {"perm-4", "asset_category", "资产分类"},
            {"perm-5", "system", "系统管理"},
            {"perm-6", "system_user", "用户管理"},
            {"perm-7", "system_role", "角色管理"},
            {"perm-8", "system_menu", "菜单管理"},
            {"perm-9", "profile", "个人中心"},
        };
        for (String[] p : permissions) {
            Permission perm = new Permission();
            perm.setId(p[0]);
            perm.setCode(p[1]);
            perm.setName(p[2]);
            permissionMapper.insert(perm);
        }
        log.info("  权限码: {} 条", permissions.length);
    }

    /** 初始化 5 个角色 */
    private void initRoles() {
        Role superAdmin = buildRole("role-001", "超级管理员", "super_admin",
                "拥有系统所有权限", List.of("dashboard", "asset", "asset_list", "asset_category",
                        "system", "system_user", "system_role", "system_menu", "profile"));
        Role systemAdmin = buildRole("role-002", "系统管理员", "system_admin",
                "管理系统用户和角色", List.of("dashboard", "system", "system_user", "system_role", "profile"));
        Role assetAdmin = buildRole("role-003", "资产管理员", "asset_admin",
                "管理资产台账和分类", List.of("dashboard", "asset", "asset_list", "asset_category", "profile"));
        Role deptAdmin = buildRole("role-004", "部门管理员", "dept_admin",
                "管理本部门资产", List.of("dashboard", "asset_list", "profile"));
        Role employee = buildRole("role-005", "普通员工", "employee",
                "查看个人资产", List.of("dashboard", "profile"));

        for (Role r : List.of(superAdmin, systemAdmin, assetAdmin, deptAdmin, employee)) {
            roleMapper.insert(r);
        }
        log.info("  角色: {} 条", 5);
    }

    private Role buildRole(String id, String name, String code, String desc, List<String> permiss) {
        Role role = new Role();
        role.setId(id);
        role.setName(name);
        role.setCode(code);
        role.setDescription(desc);
        role.setStatus(1);
        role.setPermiss(permiss);
        return role;
    }

    /** 初始化 5 个用户（密码: admin123 / 123456） */
    private void initUsers() {
        String pwd1 = passwordEncoder.encode("admin123");
        String pwd2 = passwordEncoder.encode("123456");

        User admin = buildUser("user-001", "admin", pwd1, "张三",
                "admin@company.com", "13800000001", "dept-001", "技术部",
                List.of("role-001"), List.of("超级管理员"));
        User lisi = buildUser("user-002", "lisi", pwd2, "李四",
                "lisi@company.com", "13800000002", "dept-001", "技术部",
                List.of("role-002"), List.of("系统管理员"));
        User wangwu = buildUser("user-003", "wangwu", pwd2, "王五",
                "wangwu@company.com", "13800000003", "dept-002", "行政部",
                List.of("role-003"), List.of("资产管理员"));
        User zhaoliu = buildUser("user-004", "zhaoliu", pwd2, "赵六",
                "zhaoliu@company.com", "13800000004", "dept-003", "财务部",
                List.of("role-004"), List.of("部门管理员"));
        User sunqi = buildUser("user-005", "sunqi", pwd2, "孙七",
                "sunqi@company.com", "13800000005", "dept-001", "技术部",
                List.of("role-005"), List.of("普通员工"));

        for (User u : List.of(admin, lisi, wangwu, zhaoliu, sunqi)) {
            userMapper.insert(u);
        }
        log.info("  用户: {} 条", 5);
    }

    private User buildUser(String id, String username, String password, String realName,
                           String email, String phone, String deptId, String deptName,
                           List<String> roleIds, List<String> roleNames) {
        User user = new User();
        user.setId(id);
        user.setUsername(username);
        user.setPassword(password);
        user.setRealName(realName);
        user.setEmail(email);
        user.setPhone(phone);
        user.setDepartmentId(deptId);
        user.setDepartmentName(deptName);
        user.setRoleIds(roleIds);
        user.setRoleNames(roleNames);
        user.setAvatar("");
        user.setStatus(1);
        return user;
    }

    /** 初始化菜单（4 个顶级 + 子菜单） */
    private void initMenus() {
        Menu dashboard = buildMenu("1", "0", "el-icon-data-analysis", "/dashboard", "首页概览", "dashboard", 1);
        Menu asset = buildMenu("2", "0", "el-icon-box", "2", "资产管理", "asset", 2);
        Menu assetList = buildMenu("2-1", "2", "", "/asset/list", "资产台账", "asset_list", 1);
        Menu assetCat = buildMenu("2-2", "2", "", "/asset/category", "资产分类", "asset_category", 2);
        Menu system = buildMenu("3", "0", "el-icon-setting", "3", "系统管理", "system", 3);
        Menu sysUser = buildMenu("3-1", "3", "", "/system/user", "用户管理", "system_user", 1);
        Menu sysRole = buildMenu("3-2", "3", "", "/system/role", "角色管理", "system_role", 2);
        Menu sysMenu = buildMenu("3-3", "3", "", "/system/menu", "菜单管理", "system_menu", 3);
        Menu profile = buildMenu("4", "0", "el-icon-user", "/profile", "个人中心", "profile", 4);

        for (Menu m : List.of(dashboard, asset, assetList, assetCat, system, sysUser, sysRole, sysMenu, profile)) {
            menuMapper.insert(m);
        }
        log.info("  菜单: {} 条", 9);
    }

    private Menu buildMenu(String id, String pid, String icon, String index, String title, String permiss, int sort) {
        Menu menu = new Menu();
        menu.setId(id);
        menu.setPid(pid);
        menu.setIcon(icon);
        menu.setIndex(index);
        menu.setTitle(title);
        menu.setPermiss(permiss);
        menu.setSort(sort);
        return menu;
    }

    /** 初始化 9 个资产分类 */
    private void initCategories() {
        String[][] cats = {
            {"cat-001", "办公设备",   null,       "1"},
            {"cat-002", "IT设备",     null,       "2"},
            {"cat-003", "笔记本电脑", "cat-001",  "1"},
            {"cat-004", "服务器",     "cat-002",  "1"},
            {"cat-005", "打印机",     "cat-001",  "2"},
            {"cat-006", "网络设备",   "cat-002",  "2"},
            {"cat-007", "办公家具",   null,       "3"},
            {"cat-008", "空调",       null,       "4"},
            {"cat-009", "投影设备",   "cat-001",  "3"},
        };
        for (String[] c : cats) {
            AssetCategory cat = new AssetCategory();
            cat.setId(c[0]);
            cat.setName(c[1]);
            cat.setParentId("null".equals(c[2]) ? null : c[2]);
            cat.setSort(Integer.parseInt(c[3]));
            categoryMapper.insert(cat);
        }
        log.info("  资产分类: {} 条", cats.length);
    }

    /** 初始化 5 条示例资产 */
    private void initAssets() {
        Asset a1 = buildAsset("AST-20260501-0001", "ThinkPad X1 Carbon", "cat-003", "办公设备/笔记本电脑",
                "X1 Carbon Gen 11", "联想", "SN-PF4X8K3M", new BigDecimal("12999.00"), 1,
                "in_use", "A栋-3F-301", "dept-001", "技术部", "user-002", "李四",
                LocalDate.of(2025, 6, 15), LocalDate.of(2028, 6, 15), "开发用机");
        Asset a2 = buildAsset("AST-20260501-0002", "Dell PowerEdge R750", "cat-004", "IT设备/服务器",
                "R750xs", "戴尔", "SN-DELL-R750-001", new BigDecimal("45000.00"), 2,
                "in_use", "B栋-B1-机房", "dept-001", "技术部", "user-001", "张三",
                LocalDate.of(2025, 3, 1), LocalDate.of(2028, 3, 1), "生产服务器");
        Asset a3 = buildAsset("AST-20260501-0003", "HP LaserJet Pro", "cat-005", "办公设备/打印机",
                "M404dn", "惠普", "SN-HP-M404-001", new BigDecimal("3200.00"), 1,
                "idle", "A栋-2F-公共区", "dept-002", "行政部", "user-003", "王五",
                LocalDate.of(2024, 12, 10), LocalDate.of(2026, 12, 10), "备用打印机");
        Asset a4 = buildAsset("AST-20260501-0004", "MacBook Pro 16", "cat-003", "办公设备/笔记本电脑",
                "M3 Max 16-inch", "Apple", "SN-MBP-M3-001", new BigDecimal("24999.00"), 1,
                "repairing", "A栋-3F-305", "dept-003", "财务部", "user-004", "赵六",
                LocalDate.of(2025, 8, 20), LocalDate.of(2027, 8, 20), "屏幕维修中");
        Asset a5 = buildAsset("AST-20260501-0005", "Cisco Catalyst 9300", "cat-006", "IT设备/网络设备",
                "C9300-24T", "思科", "SN-CISCO-9300-001", new BigDecimal("18500.00"), 1,
                "in_use", "B栋-B1-机房", "dept-001", "技术部", "user-001", "张三",
                LocalDate.of(2025, 1, 5), LocalDate.of(2028, 1, 5), "核心交换机");

        for (Asset a : List.of(a1, a2, a3, a4, a5)) {
            assetMapper.insert(a);
        }
        log.info("  资产: {} 条", 5);
    }

    private Asset buildAsset(String id, String name, String categoryId, String categoryName,
                             String model, String brand, String serialNumber, BigDecimal price,
                             int qty, String status, String location, String deptId, String deptName,
                             String custodianId, String custodianName,
                             LocalDate purchaseDate, LocalDate warrantyExpiry, String remark) {
        Asset a = new Asset();
        a.setId(id);
        a.setName(name);
        a.setCategoryId(categoryId);
        a.setCategoryName(categoryName);
        a.setModel(model);
        a.setBrand(brand);
        a.setSerialNumber(serialNumber);
        a.setUnitPrice(price);
        a.setQuantity(qty);
        a.setStatus(status);
        a.setLocation(location);
        a.setDepartmentId(deptId);
        a.setDepartmentName(deptName);
        a.setCustodianId(custodianId);
        a.setCustodianName(custodianName);
        a.setPurchaseDate(purchaseDate);
        a.setWarrantyExpiry(warrantyExpiry);
        a.setRemark(remark);
        return a;
    }
}
