<template>
    <div>
        <TableSearch :query="query" :options="searchOpt" :search="handleSearch" />
        <div class="container">
            <TableCustom :columns="columns" :tableData="tableData" :total="page.total" :viewFunc="handleView"
                :delFunc="handleDelete" :page-change="changePage" :editFunc="handleEdit" :refresh="getData">
                <template #toolbarBtn>
                    <el-button type="warning" :icon="CirclePlusFilled" @click="openAdd">新增</el-button>
                </template>
                <template #status="{ rows }">
                    <el-tag :type="rows.status === 1 ? 'success' : 'danger'">
                        {{ rows.status === 1 ? '启用' : '禁用' }}
                    </el-tag>
                </template>
                <template #permissions="{ rows }">
                    <el-button type="primary" size="small" plain @click="handlePermission(rows)">管理</el-button>
                </template>
            </TableCustom>
        </div>

        <!-- 新增/编辑 -->
        <el-dialog :title="isEdit ? '编辑' : '新增'" v-model="visible" width="700px" destroy-on-close
            :close-on-click-modal="false" @close="closeDialog">
            <TableEdit :form-data="rowData" :options="editOptions" :edit="isEdit" :update="handleSave" />
        </el-dialog>

        <!-- 查看详情 -->
        <el-dialog title="角色详情" v-model="visible1" width="700px" destroy-on-close>
            <TableDetail :data="viewData">
                <template #status="{ rows }">
                    <el-tag :type="rows.status === 1 ? 'success' : 'danger'">
                        {{ rows.status === 1 ? '启用' : '禁用' }}
                    </el-tag>
                </template>
            </TableDetail>
        </el-dialog>

        <!-- 权限管理 -->
        <el-dialog title="权限管理" v-model="visible2" width="500px" destroy-on-close>
            <RolePermission :permiss-options="permissOptions" />
        </el-dialog>
    </div>
</template>

<script setup lang="ts" name="system-role">
import { ref, reactive } from 'vue';
import { ElMessage } from 'element-plus';
import { CirclePlusFilled } from '@element-plus/icons-vue';
import { Role } from '@/types/role';
import { getRoleList } from '@/api/modules/role';
import TableCustom from '@/components/table-custom.vue';
import TableDetail from '@/components/table-detail.vue';
import TableSearch from '@/components/table-search.vue';
import RolePermission from './role-permission.vue';
import { FormOption, FormOptionList } from '@/types/form-option';

// 查询
const query = reactive({ name: '' });
const searchOpt = ref<FormOptionList[]>([
    { type: 'input', label: '角色名称：', prop: 'name' }
]);
const handleSearch = () => changePage(1);

// 表格
let columns = ref([
    { type: 'index', label: '序号', width: 55, align: 'center' },
    { prop: 'name', label: '角色名称' },
    { prop: 'code', label: '角色标识' },
    { prop: 'description', label: '描述' },
    { prop: 'status', label: '状态', width: 80 },
    { prop: 'permissions', label: '权限管理', width: 100 },
    { prop: 'operator', label: '操作', width: 240 },
]);
const page = reactive({ index: 1, size: 10, total: 0 });
const tableData = ref<Role[]>([]);
const getData = async () => {
    const res = await getRoleList();
    let list = res.data || [];
    if (query.name) {
        list = list.filter((r: Role) => r.name.includes(query.name));
    }
    tableData.value = list;
    page.total = list.length;
};
getData();
const changePage = (_val: number) => getData();

// 新增/编辑
const editOptions = ref<FormOption>({
    labelWidth: '100px',
    span: 24,
    list: [
        { type: 'input', label: '角色名称', prop: 'name', required: true },
        { type: 'input', label: '角色标识', prop: 'code', required: true },
        { type: 'input', label: '描述', prop: 'description' },
        { type: 'switch', label: '状态', prop: 'status', activeText: '启用', inactiveText: '禁用', activeValue: 1, inactiveValue: 0 },
    ]
});
const visible = ref(false);
const isEdit = ref(false);
const rowData = ref<Partial<Role>>({});
const openAdd = () => {
    rowData.value = { status: 1, permiss: [] };
    isEdit.value = false;
    visible.value = true;
};
const handleEdit = (row: Role) => {
    rowData.value = { ...row };
    isEdit.value = true;
    visible.value = true;
};
const handleSave = (form: Partial<Role>) => {
    if (isEdit.value) {
        const idx = tableData.value.findIndex((r: Role) => r.id === form.id);
        if (idx > -1) tableData.value[idx] = { ...tableData.value[idx], ...form };
    } else {
        const newRole = { ...form, id: `role-${Date.now()}`, createdAt: new Date().toISOString() } as Role;
        tableData.value.unshift(newRole);
        page.total++;
    }
    closeDialog();
    ElMessage.success(isEdit.value ? '编辑成功' : '新增成功');
};
const closeDialog = () => { visible.value = false; isEdit.value = false; };

// 查看详情
const visible1 = ref(false);
const viewData = ref({ row: {}, list: [] as Array<{ prop: string; label: string }> });
const handleView = (row: Role) => {
    viewData.value.row = { ...row };
    viewData.value.list = [
        { prop: 'id', label: '角色ID' },
        { prop: 'name', label: '角色名称' },
        { prop: 'code', label: '角色标识' },
        { prop: 'description', label: '描述' },
        { prop: 'status', label: '状态' },
        { prop: 'createdAt', label: '创建时间' },
    ];
    visible1.value = true;
};

// 删除
const handleDelete = (row: Role) => {
    tableData.value = tableData.value.filter((r: Role) => r.id !== row.id);
    page.total = tableData.value.length;
    ElMessage.success('删除成功');
};

// 权限管理
const visible2 = ref(false);
const permissOptions = ref({});
const handlePermission = (row: Role) => {
    visible2.value = true;
    permissOptions.value = { id: row.id, permiss: row.permiss };
};
</script>
