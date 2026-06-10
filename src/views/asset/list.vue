<template>
    <div>
        <TableSearch :query="query" :options="searchOpt" :search="handleSearch" />
        <div class="container">
            <TableCustom :columns="columns" :tableData="tableData" :total="page.total"
                :viewFunc="handleView" :delFunc="handleDelete" :editFunc="handleEdit"
                :page-change="changePage" :refresh="getData">
                <template #toolbarBtn>
                    <el-button type="warning" :icon="CirclePlusFilled" @click="openAdd">新增</el-button>
                </template>
                <template #status="{ rows }">
                    <el-tag :type="getAssetStatusTagType(rows.status)">{{ getAssetStatusText(rows.status) }}</el-tag>
                </template>
            </TableCustom>
        </div>

        <!-- 新增/编辑弹窗 -->
        <el-dialog :title="isEdit ? '编辑资产' : '新增资产'" v-model="visible" width="800px" destroy-on-close
            :close-on-click-modal="false" @close="closeDialog">
            <TableEdit :form-data="rowData" :options="editOptions" :edit="isEdit" :update="handleSave" />
        </el-dialog>

        <!-- 查看详情弹窗 -->
        <el-dialog title="资产详情" v-model="visible1" width="700px" destroy-on-close>
            <TableDetail :data="viewData" />
        </el-dialog>
    </div>
</template>

<script setup lang="ts" name="asset-list">
import { ref, reactive } from 'vue';
import { ElMessage } from 'element-plus';
import { CirclePlusFilled } from '@element-plus/icons-vue';
import type { Asset } from '@/types/asset';
import { getAssetStatusText, getAssetStatusTagType, generateAssetCode } from '@/composables/useAsset';
import { getAssetList, createAsset, updateAsset, deleteAsset } from '@/api/modules/asset';
import TableCustom from '@/components/table-custom.vue';
import TableDetail from '@/components/table-detail.vue';
import TableSearch from '@/components/table-search.vue';
import type { FormOption, FormOptionList } from '@/types/form-option';

// 查询
const query = reactive({ keyword: '', categoryName: '', status: '' });
const searchOpt = ref<FormOptionList[]>([
    { type: 'input', label: '关键词：', prop: 'keyword', placeholder: '资产名称/品牌/型号' },
    {
        type: 'select', label: '状态：', prop: 'status',
        opts: [
            { label: '全部', value: '' },
            { label: '在用', value: 'in_use' },
            { label: '闲置', value: 'idle' },
            { label: '维修中', value: 'repairing' },
            { label: '已报废', value: 'scrapped' },
            { label: '已调拨', value: 'transferred' },
        ]
    },
]);
const handleSearch = () => changePage(1);

// 表格
const columns = ref([
    { type: 'index', label: '序号', width: 55, align: 'center' },
    { prop: 'id', label: '资产编号', width: 180 },
    { prop: 'name', label: '资产名称' },
    { prop: 'categoryName', label: '分类' },
    { prop: 'brand', label: '品牌' },
    { prop: 'model', label: '规格型号' },
    { prop: 'status', label: '状态', width: 100 },
    { prop: 'departmentName', label: '所属部门' },
    { prop: 'custodianName', label: '保管人', width: 100 },
    { prop: 'operator', label: '操作', width: 240 },
]);
const page = reactive({ index: 1, size: 10, total: 0 });
const tableData = ref<Asset[]>([]);
const getData = async () => {
    try {
        const res = await getAssetList({
            keyword: query.keyword || undefined,
            status: (query.status || undefined) as any,
            page: page.index,
            pageSize: page.size,
        });
        // 后端返回 { list, total, page, pageSize }
        tableData.value = res.data?.list || [];
        page.total = res.data?.total || 0;
    } catch {
        tableData.value = [];
        page.total = 0;
    }
};
getData();
const changePage = (_val: number) => getData();

// 新增/编辑
const visible = ref(false);
const isEdit = ref(false);
const rowData = ref<Partial<Asset>>({});
const openAdd = () => {
    rowData.value = { id: generateAssetCode(), quantity: 1, status: 'in_use' };
    isEdit.value = false;
    visible.value = true;
};
const handleEdit = (row: Asset) => {
    rowData.value = { ...row };
    isEdit.value = true;
    visible.value = true;
};
const editOptions: FormOption = {
    labelWidth: '100px',
    span: 12,
    list: [
        { type: 'input', label: '资产名称', prop: 'name', required: true },
        { type: 'input', label: '资产编号', prop: 'id', disabled: true },
        { type: 'input', label: '分类', prop: 'categoryName', required: true },
        { type: 'input', label: '品牌', prop: 'brand', required: true },
        { type: 'input', label: '规格型号', prop: 'model', required: true },
        { type: 'input', label: '序列号', prop: 'serialNumber' },
        { type: 'number', label: '单价', prop: 'unitPrice' },
        { type: 'number', label: '数量', prop: 'quantity' },
        {
            type: 'select', label: '状态', prop: 'status',
            opts: [
                { label: '在用', value: 'in_use' },
                { label: '闲置', value: 'idle' },
                { label: '维修中', value: 'repairing' },
                { label: '已报废', value: 'scrapped' },
                { label: '已调拨', value: 'transferred' },
            ]
        },
        { type: 'input', label: '存放位置', prop: 'location' },
        { type: 'input', label: '所属部门', prop: 'departmentName', required: true },
        { type: 'input', label: '保管人', prop: 'custodianName', required: true },
        { type: 'date', label: '购置日期', prop: 'purchaseDate', format: 'YYYY-MM-DD' },
        { type: 'date', label: '质保到期', prop: 'warrantyExpiry', format: 'YYYY-MM-DD' },
        { type: 'input', label: '备注', prop: 'remark' },
    ]
};
const handleSave = async (form: Partial<Asset>) => {
    try {
        if (isEdit.value) {
            await updateAsset(form.id!, form);
        } else {
            await createAsset(form as any);
        }
        closeDialog();
        ElMessage.success(isEdit.value ? '编辑成功' : '新增成功');
        getData(); // 刷新列表
    } catch (error: any) {
        ElMessage.error(error?.response?.data?.error || '操作失败');
    }
};
const closeDialog = () => { visible.value = false; isEdit.value = false; };

// 查看详情
const visible1 = ref(false);
const viewData = ref({ row: {}, list: [] as Array<{ prop: string; label: string }> });
const handleView = (row: Asset) => {
    viewData.value.row = { ...row };
    viewData.value.list = [
        { prop: 'id', label: '资产编号' },
        { prop: 'name', label: '资产名称' },
        { prop: 'categoryName', label: '分类' },
        { prop: 'brand', label: '品牌' },
        { prop: 'model', label: '规格型号' },
        { prop: 'serialNumber', label: '序列号' },
        { prop: 'unitPrice', label: '单价' },
        { prop: 'quantity', label: '数量' },
        { prop: 'status', label: '状态' },
        { prop: 'location', label: '存放位置' },
        { prop: 'departmentName', label: '所属部门' },
        { prop: 'custodianName', label: '保管人' },
        { prop: 'purchaseDate', label: '购置日期' },
        { prop: 'warrantyExpiry', label: '质保到期' },
        { prop: 'remark', label: '备注' },
        { prop: 'createdAt', label: '创建时间' },
    ];
    visible1.value = true;
};

// 删除
const handleDelete = async (row: Asset) => {
    try {
        await deleteAsset(row.id);
        ElMessage.success('删除成功');
        getData(); // 刷新列表
    } catch (error: any) {
        ElMessage.error(error?.response?.data?.error || '删除失败');
    }
};
</script>
