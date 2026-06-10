package com.ams.module.auth;

import com.ams.module.auth.dto.LoginRequest;
import com.ams.module.auth.dto.LoginResponse;
import com.ams.module.role.Role;
import com.ams.module.role.RoleMapper;
import com.ams.module.user.User;
import com.ams.module.user.UserMapper;
import com.ams.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * 认证服务：登录验证 + JWT 签发
 */
@Service
public class AuthService {

    private final UserMapper userMapper;
    private final RoleMapper roleMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserMapper userMapper,
                       RoleMapper roleMapper,
                       PasswordEncoder passwordEncoder,
                       JwtUtil jwtUtil) {
        this.userMapper = userMapper;
        this.roleMapper = roleMapper;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    /**
     * 用户登录
     * @return LoginResponse（含 token + 用户名 + 角色 + 权限）
     */
    public LoginResponse login(LoginRequest request) {
        // 1. 查用户
        User user = userMapper.findByUsername(request.getUsername());
        if (user == null) {
            throw new IllegalArgumentException("用户名或密码错误");
        }
        if (user.getStatus() == 0) {
            throw new IllegalArgumentException("用户已被禁用");
        }

        // 2. 验密码
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("用户名或密码错误");
        }

        // 3. 获取用户的主角色和权限
        String roleCode = "employee";
        java.util.List<String> permissions = new java.util.ArrayList<>();

        if (user.getRoleIds() != null && !user.getRoleIds().isEmpty()) {
            String primaryRoleId = user.getRoleIds().get(0);
            Role role = roleMapper.findById(primaryRoleId);
            if (role != null && role.getStatus() == 1) {
                roleCode = role.getCode();
                if (role.getPermiss() != null) {
                    permissions.addAll(role.getPermiss());
                }
            }
        }

        // 4. 生成 JWT
        String token = jwtUtil.generateToken(user.getUsername(), roleCode, permissions);

        return LoginResponse.builder()
                .token(token)
                .username(user.getUsername())
                .role(roleCode)
                .permissions(permissions)
                .build();
    }
}
