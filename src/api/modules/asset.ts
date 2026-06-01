import request from '@/utils/request';
import type { Asset, AssetCategory, AssetQuery } from '@/types/asset';

// 获取资产列表
export const getAssetList = (params?: AssetQuery) => {
    return request<Asset[]>({
        url: './mock/assets.json',
        method: 'get',
        params,
    });
};

// 获取资产分类列表
export const getAssetCategories = () => {
    return request<AssetCategory[]>({
        url: './mock/asset-categories.json',
        method: 'get',
    });
};
