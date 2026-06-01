import type { AssetStatus, AssetCategory } from '@/types/asset';
import { AssetStatusMap, AssetStatusTagType } from '@/types/asset';

// 获取资产状态文本
export function getAssetStatusText(status: AssetStatus): string {
    return AssetStatusMap[status] || status;
}

// 获取资产状态对应的 Element Plus Tag type
export function getAssetStatusTagType(status: AssetStatus): string {
    return AssetStatusTagType[status] || '';
}

// 生成资产编号 AST-YYYYMMDD-XXXX
export function generateAssetCode(): string {
    const now = new Date();
    const dateStr = now.toISOString().slice(0, 10).replace(/-/g, '');
    const rand = String(Math.floor(Math.random() * 10000)).padStart(4, '0');
    return `AST-${dateStr}-${rand}`;
}

// 展平分类树为级联选择器 options
type CascaderOption = { value: string; label: string; children?: CascaderOption[] };

export function flattenCategories(tree: AssetCategory[]): CascaderOption[] {
    return tree.map((item) => ({
        value: item.id,
        label: item.name,
        children: item.children ? flattenCategories(item.children) : undefined,
    }));
}

// 构建分类树
export function buildCategoryTree(list: AssetCategory[]): AssetCategory[] {
    const map = new Map<string, AssetCategory>();
    const roots: AssetCategory[] = [];
    list.forEach((item) => map.set(item.id, { ...item, children: [] }));
    list.forEach((item) => {
        const node = map.get(item.id)!;
        if (item.parentId && map.has(item.parentId)) {
            map.get(item.parentId)!.children!.push(node);
        } else {
            roots.push(node);
        }
    });
    return roots;
}
