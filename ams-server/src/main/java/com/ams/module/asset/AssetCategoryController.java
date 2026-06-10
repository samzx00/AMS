package com.ams.module.asset;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 资产分类接口
 */
@RestController
@RequestMapping("/api/asset-categories")
public class AssetCategoryController {

    private final AssetCategoryService categoryService;

    public AssetCategoryController(AssetCategoryService categoryService) {
        this.categoryService = categoryService;
    }

    /** 查询全部分类 */
    @GetMapping
    public List<AssetCategory> list() {
        return categoryService.findAll();
    }

    /** 按 ID 查询 */
    @GetMapping("/{id}")
    public AssetCategory getById(@PathVariable String id) {
        return categoryService.findById(id);
    }

    /** 新增分类 */
    @PostMapping
    public AssetCategory create(@RequestBody AssetCategory category) {
        return categoryService.create(category);
    }

    /** 更新分类 */
    @PutMapping("/{id}")
    public AssetCategory update(@PathVariable String id, @RequestBody AssetCategory category) {
        return categoryService.update(id, category);
    }

    /** 删除分类 */
    @DeleteMapping("/{id}")
    public Map<String, Boolean> delete(@PathVariable String id) {
        categoryService.delete(id);
        return Map.of("success", true);
    }
}
