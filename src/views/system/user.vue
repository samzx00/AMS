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
            </TableCustom>
        </div>

        <!-- 新增/编辑 -->
        <el-dialog :title="isEdit ? '编辑' : '新增'" v-model="visible" width="700px" destroy-on-close
            :close-on-click-modal="false" @close="closeDialog">
            <TableEdit :form-data="rowData" :options="editOptions" :edit="isEdit" :update="handleSave" />
        </el-dialog>

        <!-- 查看详情 -->
        <el-dialog title="用户详情" v-model="visible1" width="700px" destroy-on-close>
            <TableDetail :data="viewData">
                <template #status="{ rows }">
                    <el-tag :type="rows.status === 1 ? 'success' : 'danger'">
                        {{ rows.status === 1 ? '启用' : '禁用' }}
                    </el-tag>
                </template>
            </TableDetail>
        </el-dialog>
    </div>
</template>

<script setup lang="ts" name="system-user">
import { ref, reactive } from 'vue';
import { ElMessage } from 'element-plus';
import { CirclePlusFilled } from '@element-plus/icons-vue';
import { User } from '@/types/user';
import { getUserList } from '@/api/modules/user';
import TableCustom from '@/components/table-custom.vue';
import TableDetail from '@/components/table-detail.vue';
import TableSearch from '@/components/table-search.vue';
import { FormOption, FormOptionList } from '@/types/form-option';

// 查询
const query = reactive({ realName: '' });
const searchOpt = ref<FormOptionList[]>([
    { type: 'input', label: '姓名：', prop: 'realName' }
]);
const handleSearch = () => changePage(1);

// 表格
let columns = ref([
    { type: 'index', label: '序号', width: 55, align: 'center' },
    { prop: 'username', label: '用户名' },
    { prop: 'realName', label: '姓名' },
    { prop: 'phone', label: '手机号' },
    { prop: 'departmentName', label: '所属部门' },
    { prop: 'roleNames', label: '角色' },
    { prop: 'status', label: '状态', width: 80 },
    { prop: 'operator', label: '操作', width: 240 },
]);
const page = reactive({ index: 1, size: 10, total: 0 });
const tableData = ref<User[]>([]);
const getData = async () => {
    const res = await getUserList();
    let list = res.data || [];
    if (query.realName) {
        list = list.filter((u: User) => u.realName.includes(query.realName));
    }
    tableData.value = list;
    page.total = list.length;
};
getData();
const changePage = (_val: number) => getData();

// 新增/编辑
const editOptions = ref<FormOption>({
    labelWidth: '100px',
    span: 12,
    list: [
        { type: 'input', label: '用户名', prop: 'username', required: true },
        { type: 'input', label: '姓名', prop: 'realName', required: true },
        { type: 'input', label: '密码', prop: 'password' },
        { type: 'input', label: '手机号', prop: 'phone' },
        { type: 'input', label: '邮箱', prop: 'email' },
        { type: 'input', label: '部门', prop: 'departmentName' },
        { type: 'input', label: '角色', prop: 'roleNames' },
        { type: 'switch', label: '状态', prop: 'status', activeText: '启用', inactiveText: '禁用', activeValue: 1, inactiveValue: 0 },
    ]
});
const visible = ref(false);
const isEdit = ref(false);
const rowData = ref<Partial<User>>({});
const openAdd = () => {
    rowData.value = { status: 1 };
    isEdit.value = false;
    visible.value = true;
};
const handleEdit = (row: User) => {
    rowData.value = { ...row };
    isEdit.value = true;
    visible.value = true;
};
const handleSave = (form: Partial<User>) => {
    if (isEdit.value) {
        const idx = tableData.value.findIndex((u: User) => u.id === form.id);
        if (idx > -1) tableData.value[idx] = { ...tableData.value[idx], ...form };
    } else {
        const newUser = { ...form, id: `user-${Date.now()}`, roleNames: [], createdAt: new Date().toISOString() } as User;
        tableData.value.unshift(newUser);
        page.total++;
    }
    closeDialog();
    ElMessage.success(isEdit.value ? '编辑成功' : '新增成功');
};
const closeDialog = () => { visible.value = false; isEdit.value = false; };

// 查看详情
const visible1 = ref(false);
const viewData = ref({ row: {}, list: [] as Array<{ prop: string; label: string }> });
const handleView = (row: User) => {
    viewData.value.row = { ...row };
    viewData.value.list = [
        { prop: 'id', label: '用户ID' },
        { prop: 'username', label: '用户名' },
        { prop: 'realName', label: '姓名' },
        { prop: 'email', label: '邮箱' },
        { prop: 'phone', label: '手机号' },
        { prop: 'departmentName', label: '所属部门' },
        { prop: 'roleNames', label: '角色' },
        { prop: 'status', label: '状态' },
        { prop: 'createdAt', label: '注册时间' },
    ];
    visible1.value = true;
};

// 删除
const handleDelete = (row: User) => {
    tableData.value = tableData.value.filter((u: User) => u.id !== row.id);
    page.total = tableData.value.length;
    ElMessage.success('删除成功');
};
</script>
