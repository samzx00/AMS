package com.ams.module.user;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 用户实体
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    /** 用户ID */
    private String id;

    /** 用户名 */
    private String username;

    /**
     * 密码（BCrypt加密）
     * 写时接收，读时忽略（不返回给前端）
     */
    @JsonIgnore
    private String password;

    /** 真实姓名 */
    private String realName;

    /** 邮箱 */
    private String email;

    /** 手机号 */
    private String phone;

    /** 部门ID */
    private String departmentId;

    /** 部门名称 */
    private String departmentName;

    /** 角色ID列表 */
    private List<String> roleIds;

    /** 角色名称列表（冗余） */
    private List<String> roleNames;

    /** 头像URL */
    private String avatar;

    /** 状态: 0=禁用, 1=启用 */
    private Integer status;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    /**
     * 仅用于接收前端传的密码（写时）
     * JSON 反序列化时 password 字段由此接收
     */
    @JsonProperty("password")
    public void setPasswordFromJson(String password) {
        this.password = password;
    }
}
