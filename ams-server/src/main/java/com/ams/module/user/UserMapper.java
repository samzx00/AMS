package com.ams.module.user;

import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 用户 Mapper
 */
@Mapper
public interface UserMapper {

    /** 查询全部用户 */
    @Select("SELECT * FROM users ORDER BY created_at DESC")
    @Results({
        @Result(column = "real_name", property = "realName"),
        @Result(column = "department_id", property = "departmentId"),
        @Result(column = "department_name", property = "departmentName"),
        @Result(column = "role_ids", property = "roleIds", typeHandler = com.ams.common.JsonListTypeHandler.class),
        @Result(column = "role_names", property = "roleNames", typeHandler = com.ams.common.JsonListTypeHandler.class),
        @Result(column = "created_at", property = "createdAt")
    })
    List<User> findAll();

    /** 按用户名查询（含密码，用于登录验证） */
    @Select("SELECT * FROM users WHERE username = #{username}")
    @Results({
        @Result(column = "real_name", property = "realName"),
        @Result(column = "department_id", property = "departmentId"),
        @Result(column = "department_name", property = "departmentName"),
        @Result(column = "role_ids", property = "roleIds", typeHandler = com.ams.common.JsonListTypeHandler.class),
        @Result(column = "role_names", property = "roleNames", typeHandler = com.ams.common.JsonListTypeHandler.class),
        @Result(column = "created_at", property = "createdAt")
    })
    User findByUsername(@Param("username") String username);

    /** 按ID查询 */
    @Select("SELECT * FROM users WHERE id = #{id}")
    @Results({
        @Result(column = "real_name", property = "realName"),
        @Result(column = "department_id", property = "departmentId"),
        @Result(column = "department_name", property = "departmentName"),
        @Result(column = "role_ids", property = "roleIds", typeHandler = com.ams.common.JsonListTypeHandler.class),
        @Result(column = "role_names", property = "roleNames", typeHandler = com.ams.common.JsonListTypeHandler.class),
        @Result(column = "created_at", property = "createdAt")
    })
    User findById(@Param("id") String id);

    /** 新增用户 */
    @Insert("""
        INSERT INTO users (id, username, password, real_name, email, phone,
            department_id, department_name, role_ids, role_names, avatar, status, created_at)
        VALUES (#{id}, #{username}, #{password}, #{realName}, #{email}, #{phone},
            #{departmentId}, #{departmentName},
            #{roleIds, typeHandler=com.ams.common.JsonListTypeHandler},
            #{roleNames, typeHandler=com.ams.common.JsonListTypeHandler},
            #{avatar}, #{status}, NOW())
    """)
    int insert(User user);

    /** 更新用户 */
    @Update("""
        <script>
        UPDATE users SET real_name=#{realName}, email=#{email}, phone=#{phone},
            department_id=#{departmentId}, department_name=#{departmentName},
            role_ids=#{roleIds, typeHandler=com.ams.common.JsonListTypeHandler},
            role_names=#{roleNames, typeHandler=com.ams.common.JsonListTypeHandler},
            avatar=#{avatar}, status=#{status}
            <if test='password != null and password != \"\"'>, password=#{password}</if>
        WHERE id=#{id}
        </script>
    """)
    int update(User user);

    /** 删除用户 */
    @Delete("DELETE FROM users WHERE id = #{id}")
    int deleteById(@Param("id") String id);
}
