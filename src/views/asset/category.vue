<template>
    <div class="container">
        <div class="category-header">
            <el-button type="primary" :icon="Plus" @click="openAdd(null)">新增一级分类</el-button>
        </div>
        <el-table :data="flatList" border style="width: 100%" row-key="id">
            <el-table-column prop="name" label="分类名称" />
            <el-table-column prop="parentId" label="父级ID" width="120">
                <template #default="{ row }">
                    {{ row.parentId || '-' }}
                </template>
            </el-table-column>
            <el-table-column prop="sort" label="排序" width="80" />
            <el-table-column label="操作" width="200" align="center">
                <template #default="{ row }">
                    <el-button type="primary" size="small" :icon="Plus" @click="openAdd(row.id)">添加子分类</el-button>
                    <el-button type="warning" size="small" :icon="Edit" @click="openEdit(row)">编辑</el-button>
                    <el-button type="danger" size="small" :icon="Delete" @click="handleDelete(row)">删除</el-button>
                </template>
            </el-table-column>
        </el-table>

        <!-- 新增/编辑分类弹窗 -->
        <el-dialog :title="isEdit ? '编辑分类' : '新增分类'" v-model="visible" width="500px" destroy-on-close
            :close-on-click-modal="false">
            <el-form :model="form" label-width="80px">
                <el-form-item label="分类名称" required>
                    <el-input v-model="form.name" placeholder="请输入分类名称" />
                </el-form-item>
                <el-form-item label="父级分类">
                    <el-select v-model="form.parentId" placeholder="请选择父级分类" clearable style="width: 100%">
                        <el-option v-for="item in categories" :key="item.id" :label="item.name" :value="item.id" />
                    </el-select>
                </el-form-item>
                <el-form-item label="排序">
                    <el-input-number v-model="form.sort" :min="0" controls-position="right" />
                </el-form-item>
            </el-form>
            <template #footer>
                <el-button @click="visible = false">取消</el-button>
                <el-button type="primary" @click="handleSave">确定</el-button>
            </template>
        </el-dialog>
    </div>
</template>

<script setup lang="ts" name="asset-category">
import { ref, computed } from 'vue';
import { ElMessage, ElMessageBox } from 'element-plus';
import { Plus, Edit, Delete } from '@element-plus/icons-vue';
import type { AssetCategory } from '@/types/asset';
import { getAssetCategories } from '@/api/modules/asset';

const categories = ref<AssetCategory[]>([]);
const loadData = async () => {
    const res = await getAssetCategories();
    categories.value = res.data || [];
};
loadData();

// 展平列表用于表格展示
const flatList = computed(() => categories.value);

// 新增/编辑
const visible = ref(false);
const isEdit = ref(false);
const form = ref({ id: '', name: '', parentId: null as string | null, sort: 0 });
let editingId = '';

const openAdd = (parentId: string | null) => {
    isEdit.value = false;
    form.value = { id: '', name: '', parentId, sort: 0 };
    editingId = '';
    visible.value = true;
};

const openEdit = (row: AssetCategory) => {
    isEdit.value = true;
    editingId = row.id;
    form.value = { ...row };
    visible.value = true;
};

const handleSave = () => {
    if (!form.value.name) {
        ElMessage.warning('请输入分类名称');
        return;
    }
    if (isEdit.value) {
        const idx = categories.value.findIndex((c) => c.id === editingId);
        if (idx > -1) {
            categories.value[idx] = { ...categories.value[idx], ...form.value, id: editingId };
        }
    } else {
        const newId = `cat-${Date.now()}`;
        categories.value.push({ ...form.value, id: newId, children: [] } as AssetCategory);
    }
    visible.value = false;
    ElMessage.success(isEdit.value ? '编辑成功' : '新增成功');
};

const handleDelete = (row: AssetCategory) => {
    ElMessageBox.confirm('确定要删除该分类吗？', '提示', { type: 'warning' })
        .then(() => {
            categories.value = categories.value.filter((c) => c.id !== row.id);
            ElMessage.success('删除成功');
        })
        .catch(() => { });
};
</script>

<style scoped>
.category-header {
    margin-bottom: 16px;
}
</style>
