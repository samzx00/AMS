import request from '@/utils/request';
import type { Asset, AssetCategory, AssetQuery, AssetForm } from '@/types/asset';

/** 分页响应 */
interface PageResult<T> {
    list: T[];
    total: number;
    page: number;
    pageSize: number;
}

/** 获取资产列表（分页+筛选） */
export const getAssetList = (params?: AssetQuery) => {
    return request<PageResult<Asset>>({
        url: '/api/assets',
        method: 'get',
        params,
    });
};

/** 按 ID 获取资产 */
export const getAssetById = (id: string) => {
    return request<Asset>({
        url: `/api/assets/${id}`,
        method: 'get',
    });
};

/** 新增资产 */
export const createAsset = (data: AssetForm) => {
    return request<Asset>({
        url: '/api/assets',
        method: 'post',
        data,
    });
};

/** 更新资产 */
export const updateAsset = (id: string, data: Partial<AssetForm>) => {
    return request<Asset>({
        url: `/api/assets/${id}`,
        method: 'put',
        data,
    });
};

/** 删除资产 */
export const deleteAsset = (id: string) => {
    return request<{ success: boolean }>({
        url: `/api/assets/${id}`,
        method: 'delete',
    });
};

/** 获取资产分类列表 */
export const getAssetCategories = () => {
    return request<AssetCategory[]>({
        url: '/api/asset-categories',
        method: 'get',
    });
};

/** 新增分类 */
export const createAssetCategory = (data: Partial<AssetCategory>) => {
    return request<AssetCategory>({
        url: '/api/asset-categories',
        method: 'post',
        data,
    });
};

/** 更新分类 */
export const updateAssetCategory = (id: string, data: Partial<AssetCategory>) => {
    return request<AssetCategory>({
        url: `/api/asset-categories/${id}`,
        method: 'put',
        data,
    });
};

/** 删除分类 */
export const deleteAssetCategory = (id: string) => {
    return request<{ success: boolean }>({
        url: `/api/asset-categories/${id}`,
        method: 'delete',
    });
};
