package com.ams.module.role;

import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 角色 Mapper
 */
@Mapper
public interface RoleMapper {

    /** 查询全部角色 */
    @Select("SELECT id, name, code, description, status, permiss, created_at FROM roles ORDER BY created_at ASC")
    @Results({
        @Result(column = "created_at", property = "createdAt"),
        @Result(column = "permiss", property = "permiss", typeHandler = com.ams.common.JsonListTypeHandler.class)
    })
    List<Role> findAll();

    /** 按code查询角色 */
    @Select("SELECT id, name, code, description, status, permiss, created_at FROM roles WHERE code = #{code}")
    @Results({
        @Result(column = "created_at", property = "createdAt"),
        @Result(column = "permiss", property = "permiss", typeHandler = com.ams.common.JsonListTypeHandler.class)
    })
    Role findByCode(@Param("code") String code);

    /** 按ID查询 */
    @Select("SELECT id, name, code, description, status, permiss, created_at FROM roles WHERE id = #{id}")
    @Results({
        @Result(column = "created_at", property = "createdAt"),
        @Result(column = "permiss", property = "permiss", typeHandler = com.ams.common.JsonListTypeHandler.class)
    })
    Role findById(@Param("id") String id);

    /** 新增角色 */
    @Insert("""
        INSERT INTO roles (id, name, code, description, status, permiss, created_at)
        VALUES (#{id}, #{name}, #{code}, #{description}, #{status},
            #{permiss, typeHandler=com.ams.common.JsonListTypeHandler}, NOW())
    """)
    int insert(Role role);

    /** 更新角色 */
    @Update("""
        UPDATE roles SET name=#{name}, description=#{description}, status=#{status},
            permiss=#{permiss, typeHandler=com.ams.common.JsonListTypeHandler}
        WHERE id=#{id}
    """)
    int update(Role role);

    /** 删除角色 */
    @Delete("DELETE FROM roles WHERE id = #{id}")
    int deleteById(@Param("id") String id);
}
