package com.ams.module.user;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 用户管理接口
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /** 查询全部用户 */
    @GetMapping
    public List<User> list() {
        return userService.findAll();
    }

    /** 按 ID 查询 */
    @GetMapping("/{id}")
    public User getById(@PathVariable String id) {
        return userService.findById(id);
    }

    /** 新增用户 */
    @PostMapping
    public User create(@RequestBody User user) {
        return userService.create(user);
    }

    /** 更新用户 */
    @PutMapping("/{id}")
    public User update(@PathVariable String id, @RequestBody User user) {
        return userService.update(id, user);
    }

    /** 删除用户 */
    @DeleteMapping("/{id}")
    public Map<String, Boolean> delete(@PathVariable String id) {
        userService.delete(id);
        return Map.of("success", true);
    }
}
