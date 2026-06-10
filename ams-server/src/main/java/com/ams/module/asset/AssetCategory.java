package com.ams.module.asset;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 资产分类实体（平铺结构，前端构建树形）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssetCategory {

    /** 分类ID */
    private String id;

    /** 分类名称 */
    private String name;

    /** 父分类ID（null = 顶级分类） */
    private String parentId;

    /** 排序 */
    private Integer sort;
}
