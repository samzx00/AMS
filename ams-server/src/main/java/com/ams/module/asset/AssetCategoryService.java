package com.ams.module.asset;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * 资产分类服务
 */
@Service
public class AssetCategoryService {

    private final AssetCategoryMapper categoryMapper;

    public AssetCategoryService(AssetCategoryMapper categoryMapper) {
        this.categoryMapper = categoryMapper;
    }

    /** 查询全部分类（平铺） */
    public List<AssetCategory> findAll() {
        return categoryMapper.findAll();
    }

    /** 按 ID 查询 */
    public AssetCategory findById(String id) {
        AssetCategory cat = categoryMapper.findById(id);
        if (cat == null) {
            throw new IllegalArgumentException("分类不存在: " + id);
        }
        return cat;
    }

    /** 新增分类 */
    public AssetCategory create(AssetCategory category) {
        if (category.getId() == null || category.getId().isBlank()) {
            category.setId("cat-" + UUID.randomUUID().toString().substring(0, 8));
        }
        categoryMapper.insert(category);
        return category;
    }

    /** 更新分类 */
    public AssetCategory update(String id, AssetCategory category) {
        findById(id);
        category.setId(id);
        categoryMapper.update(category);
        return category;
    }

    /** 删除分类 */
    public void delete(String id) {
        findById(id);
        categoryMapper.deleteById(id);
    }
}
