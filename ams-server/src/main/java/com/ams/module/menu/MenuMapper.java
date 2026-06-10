package com.ams.module.menu;

import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 菜单 Mapper
 */
@Mapper
public interface MenuMapper {

    /** 查询全部菜单（平铺，按 sort 排序） */
    @Select("SELECT id, pid, icon, idx AS `index`, title, permiss, sort FROM menus ORDER BY sort ASC")
    List<Menu> findAll();

    /** 按ID查询 */
    @Select("SELECT id, pid, icon, idx AS `index`, title, permiss, sort FROM menus WHERE id = #{id}")
    Menu findById(@Param("id") String id);

    /** 新增菜单 */
    @Insert("""
        INSERT INTO menus (id, pid, icon, idx, title, permiss, sort)
        VALUES (#{id}, #{pid}, #{icon}, #{index}, #{title}, #{permiss}, #{sort})
    """)
    int insert(Menu menu);

    /** 更新菜单 */
    @Update("""
        UPDATE menus SET pid=#{pid}, icon=#{icon}, idx=#{index},
            title=#{title}, permiss=#{permiss}, sort=#{sort}
        WHERE id=#{id}
    """)
    int update(Menu menu);

    /** 删除菜单 */
    @Delete("DELETE FROM menus WHERE id = #{id}")
    int deleteById(@Param("id") String id);
}
