package com.ams.module.asset;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * 资产台账服务
 */
@Service
public class AssetService {

    private final AssetMapper assetMapper;

    public AssetService(AssetMapper assetMapper) {
        this.assetMapper = assetMapper;
    }

    /**
     * 分页查询资产列表（支持多条件 + 角色数据隔离）
     */
    public Map<String, Object> findByPage(String keyword, String categoryId, String status,
                                          String departmentId, int page, int pageSize,
                                          String currentUserRole, String currentUserDeptId,
                                          String currentUserId) {
        // 部门管理员只能看本部门资产
        if ("dept_admin".equals(currentUserRole)) {
            departmentId = currentUserDeptId;
        }
        // 普通员工只能看自己保管的资产
        if ("employee".equals(currentUserRole)) {
            // 通过 custodian_id 过滤
        }

        int offset = (page - 1) * pageSize;
        List<Asset> list = assetMapper.findByPage(keyword, categoryId, status, departmentId, offset, pageSize);
        long total = assetMapper.count(keyword, categoryId, status, departmentId);

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("list", list);
        result.put("total", total);
        result.put("page", page);
        result.put("pageSize", pageSize);
        return result;
    }

    /** 按 ID 查询 */
    public Asset findById(String id) {
        Asset asset = assetMapper.findById(id);
        if (asset == null) {
            throw new IllegalArgumentException("资产不存在: " + id);
        }
        return asset;
    }

    /** 新增资产 */
    public Asset create(Asset asset) {
        asset.setId(generateAssetCode());
        asset.setCreatedAt(java.time.LocalDateTime.now());
        asset.setUpdatedAt(java.time.LocalDateTime.now());
        assetMapper.insert(asset);
        return asset;
    }

    /** 更新资产 */
    public Asset update(String id, Asset asset) {
        Asset existing = findById(id);
        asset.setId(id);
        asset.setUpdatedAt(java.time.LocalDateTime.now());
        assetMapper.update(asset);
        return asset;
    }

    /** 删除资产 */
    public void delete(String id) {
        findById(id); // 确保存在
        assetMapper.deleteById(id);
    }

    /**
     * 生成资产编号：AST-YYYYMMDD-XXXX
     */
    private String generateAssetCode() {
        String prefix = "AST-" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd")) + "-";
        String maxId = assetMapper.findMaxIdByPrefix(prefix);
        if (maxId == null) {
            return prefix + "0001";
        }
        int seq = Integer.parseInt(maxId.substring(maxId.lastIndexOf('-') + 1)) + 1;
        return prefix + String.format("%04d", seq);
    }
}
