import { ref } from 'vue';

export function useFormDialog<T extends Record<string, unknown>>(defaultForm: T) {
    const dialogVisible = ref(false);
    const dialogTitle = ref('');
    const form = ref<T>({ ...defaultForm }) as ReturnType<typeof ref<T>>;
    const submitLoading = ref(false);
    const isEdit = ref(false);
    let editingId = '';

    // 打开新增弹窗
    const openAdd = () => {
        isEdit.value = false;
        editingId = '';
        dialogTitle.value = '新增';
        form.value = { ...defaultForm };
        dialogVisible.value = true;
    };

    // 打开编辑弹窗
    const openEdit = (row: T) => {
        isEdit.value = true;
        editingId = (row as Record<string, unknown>).id as string;
        dialogTitle.value = '编辑';
        form.value = { ...row };
        dialogVisible.value = true;
    };

    // 关闭弹窗
    const close = () => {
        dialogVisible.value = false;
        form.value = { ...defaultForm };
    };

    // 提交 — 返回当前表单数据，由调用方处理持久化
    const submit = async (saveFn: (form: T, isEdit: boolean, id: string) => Promise<void>) => {
        submitLoading.value = true;
        try {
            await saveFn(form.value, isEdit.value, editingId);
            close();
        } finally {
            submitLoading.value = false;
        }
    };

    return {
        dialogVisible,
        dialogTitle,
        form,
        submitLoading,
        isEdit,
        openAdd,
        openEdit,
        close,
        submit,
    };
}
