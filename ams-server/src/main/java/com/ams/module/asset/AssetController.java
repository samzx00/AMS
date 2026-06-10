package com.ams.module.asset;

import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Map;

/**
 * 资产台账接口
 */
@RestController
@RequestMapping("/api/assets")
public class AssetController {

    private final AssetService assetService;

    public AssetController(AssetService assetService) {
        this.assetService = assetService;
    }

    /**
     * 分页查询资产列表
     * GET /api/assets?keyword=&categoryId=&status=&departmentId=&page=1&pageSize=10
     */
    @GetMapping
    public Map<String, Object> list(@RequestParam(required = false) String keyword,
                                     @RequestParam(required = false) String categoryId,
                                     @RequestParam(required = false) String status,
                                     @RequestParam(required = false) String departmentId,
                                     @RequestParam(defaultValue = "1") int page,
                                     @RequestParam(defaultValue = "10") int pageSize,
                                     Principal principal) {
        // TODO: 从 Principal / SecurityContext 获取角色和部门信息用于数据隔离
        return assetService.findByPage(keyword, categoryId, status, departmentId,
                page, pageSize, null, null, null);
    }

    /** 按 ID 查询 */
    @GetMapping("/{id}")
    public Asset getById(@PathVariable String id) {
        return assetService.findById(id);
    }

    /** 新增资产 */
    @PostMapping
    public Asset create(@RequestBody Asset asset) {
        return assetService.create(asset);
    }

    /** 更新资产 */
    @PutMapping("/{id}")
    public Asset update(@PathVariable String id, @RequestBody Asset asset) {
        return assetService.update(id, asset);
    }

    /** 删除资产 */
    @DeleteMapping("/{id}")
    public Map<String, Boolean> delete(@PathVariable String id) {
        assetService.delete(id);
        return Map.of("success", true);
    }
}
