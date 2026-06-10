package com.ams.module.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * 用户服务
 */
@Service
public class UserService {

    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserMapper userMapper, PasswordEncoder passwordEncoder) {
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }

    /** 查询全部用户 */
    public List<User> findAll() {
        return userMapper.findAll();
    }

    /** 按 ID 查询 */
    public User findById(String id) {
        User user = userMapper.findById(id);
        if (user == null) {
            throw new IllegalArgumentException("用户不存在: " + id);
        }
        return user;
    }

    /** 新增用户 */
    public User create(User user) {
        if (userMapper.findByUsername(user.getUsername()) != null) {
            throw new IllegalArgumentException("用户名已存在: " + user.getUsername());
        }
        if (user.getId() == null || user.getId().isBlank()) {
            user.setId("user-" + UUID.randomUUID().toString().substring(0, 8));
        }
        // 密码加密
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userMapper.insert(user);
        return user;
    }

    /** 更新用户 */
    public User update(String id, User user) {
        findById(id);
        user.setId(id);
        // 如果传了新密码，加密
        if (user.getPassword() != null && !user.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        userMapper.update(user);
        return user;
    }

    /** 删除用户 */
    public void delete(String id) {
        findById(id);
        userMapper.deleteById(id);
    }
}
