package com.ams.security;

import com.ams.module.user.User;
import com.ams.module.user.UserMapper;
import com.ams.module.role.Role;
import com.ams.module.role.RoleMapper;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Spring Security 用户详情加载服务
 * 从数据库加载用户、角色、权限信息
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserMapper userMapper;
    private final RoleMapper roleMapper;

    public UserDetailsServiceImpl(UserMapper userMapper, RoleMapper roleMapper) {
        this.userMapper = userMapper;
        this.roleMapper = roleMapper;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userMapper.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("用户不存在: " + username);
        }
        if (user.getStatus() == 0) {
            throw new UsernameNotFoundException("用户已被禁用: " + username);
        }

        // 收集权限：角色码 + 权限码
        List<SimpleGrantedAuthority> authorities = new ArrayList<>();

        if (user.getRoleIds() != null) {
            for (String roleId : user.getRoleIds()) {
                Role role = roleMapper.findById(roleId);
                if (role != null && role.getStatus() == 1) {
                    // 角色码作为 ROLE_ 前缀的权限
                    authorities.add(new SimpleGrantedAuthority("ROLE_" + role.getCode()));
                    // 所有权限码
                    if (role.getPermiss() != null) {
                        role.getPermiss().forEach(p ->
                            authorities.add(new SimpleGrantedAuthority(p))
                        );
                    }
                }
            }
        }

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                user.getStatus() == 1,
                true, true, true,
                authorities
        );
    }
}
