<template>
    <div>
        <div class="container">
            <TableCustom :columns="columns" :tableData="tableData" row-key="index" :has-pagination="false"
                :viewFunc="handleView" :delFunc="handleDelete" :editFunc="handleEdit">
                <template #toolbarBtn>
                    <el-button type="warning" :icon="CirclePlusFilled" @click="openAdd">新增</el-button>
                </template>
                <template #icon="{ rows }">
                    <el-icon v-if="rows.icon">
                        <component :is="rows.icon" />
                    </el-icon>
                </template>
            </TableCustom>
        </div>

        <!-- 新增/编辑 -->
        <el-dialog :title="isEdit ? '编辑' : '新增'" v-model="visible" width="700px" destroy-on-close
            :close-on-click-modal="false" @close="closeDialog">
            <TableEdit :form-data="rowData" :options="editOptions" :edit="isEdit" :update="handleSave">
                <template #parent>
                    <el-cascader v-model="rowData.pid" :options="cascaderOptions"
                        :props="{ checkStrictly: true, value: 'id', label: 'title' }" clearable style="width: 100%" />
                </template>
            </TableEdit>
        </el-dialog>

        <!-- 查看详情 -->
        <el-dialog title="菜单详情" v-model="visible1" width="700px" destroy-on-close>
            <TableDetail :data="viewData">
                <template #icon="{ rows }">
                    <el-icon v-if="rows.icon">
                        <component :is="rows.icon" />
                    </el-icon>
                </template>
            </TableDetail>
        </el-dialog>
    </div>
</template>

<script setup lang="ts" name="system-menu">
import { ref } from 'vue';
import { ElMessage } from 'element-plus';
import { CirclePlusFilled } from '@element-plus/icons-vue';
import { Menus } from '@/types/menu';
import TableCustom from '@/components/table-custom.vue';
import TableDetail from '@/components/table-detail.vue';
import { FormOption } from '@/types/form-option';
import { menuData } from '@/components/menu';

// 表格
const columns = ref([
    { prop: 'title', label: '菜单名称', align: 'left' },
    { prop: 'icon', label: '图标' },
    { prop: 'index', label: '路由路径' },
    { prop: 'id', label: '权限标识' },
    { prop: 'operator', label: '操作', width: 240 },
]);

// 扁平化菜单数据用于表格展示
const flattenMenus = (list: Menus[]): Menus[] => {
    const result: Menus[] = [];
    list.forEach((item) => {
        result.push({ ...item });
        if (item.children) {
            result.push(...flattenMenus(item.children));
        }
    });
    return result;
};
const tableData = ref<Menus[]>(flattenMenus(menuData));

// 级联选择器选项
const buildCascaderOptions = (data: Menus[]) => {
    return data.map((item) => {
        const opt: Record<string, unknown> = { title: item.title, id: item.id };
        if (item.children) {
            opt.children = buildCascaderOptions(item.children);
        }
        return opt;
    });
};
const cascaderOptions = ref(buildCascaderOptions(menuData));

// 新增/编辑
const editOptions = ref<FormOption>({
    labelWidth: '100px',
    span: 12,
    list: [
        { type: 'input', label: '菜单名称', prop: 'title', required: true },
        { type: 'input', label: '路由路径', prop: 'index', required: true },
        { type: 'input', label: '图标', prop: 'icon' },
        { type: 'input', label: '权限标识', prop: 'id' },
        { type: 'parent', label: '父菜单', prop: 'parent' },
    ]
});
const visible = ref(false);
const isEdit = ref(false);
const rowData = ref<Partial<Menus>>({});
const openAdd = () => {
    rowData.value = {};
    isEdit.value = false;
    visible.value = true;
};
const handleEdit = (row: Menus) => {
    rowData.value = { ...row };
    isEdit.value = true;
    visible.value = true;
};
const handleSave = () => {
    closeDialog();
    ElMessage.success(isEdit.value ? '编辑成功' : '新增成功');
};
const closeDialog = () => { visible.value = false; isEdit.value = false; };

// 查看详情
const visible1 = ref(false);
const viewData = ref({ row: {}, list: [] as Array<{ prop: string; label: string }> });
const handleView = (row: Menus) => {
    viewData.value.row = { ...row };
    viewData.value.list = [
        { prop: 'id', label: '菜单ID' },
        { prop: 'pid', label: '父菜单ID' },
        { prop: 'title', label: '菜单名称' },
        { prop: 'index', label: '路由路径' },
        { prop: 'icon', label: '图标' },
    ];
    visible1.value = true;
};

// 删除
const handleDelete = (row: Menus) => {
    ElMessage.success('删除成功');
};
</script>
