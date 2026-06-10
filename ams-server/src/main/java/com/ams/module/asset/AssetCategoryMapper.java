package com.ams.module.asset;

import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 资产分类 Mapper
 */
@Mapper
public interface AssetCategoryMapper {

    /** 查询全部分类（平铺，按 sort 排序） */
    @Select("SELECT * FROM asset_categories ORDER BY sort ASC")
    List<AssetCategory> findAll();

    /** 按ID查询 */
    @Select("SELECT * FROM asset_categories WHERE id = #{id}")
    AssetCategory findById(@Param("id") String id);

    /** 新增分类 */
    @Insert("INSERT INTO asset_categories (id, name, parent_id, sort) VALUES (#{id}, #{name}, #{parentId}, #{sort})")
    int insert(AssetCategory category);

    /** 更新分类 */
    @Update("UPDATE asset_categories SET name=#{name}, parent_id=#{parentId}, sort=#{sort} WHERE id=#{id}")
    int update(AssetCategory category);

    /** 删除分类 */
    @Delete("DELETE FROM asset_categories WHERE id = #{id}")
    int deleteById(@Param("id") String id);
}
