import { ref, reactive, type Ref } from 'vue';

interface Pagination {
    currentPage: number;
    pageSize: number;
    total: number;
}

export function useTable<T>(fetchFn: (params: Record<string, unknown>) => Promise<{ data: T[] }>) {
    const tableData = ref<T[]>([]) as Ref<T[]>;
    const loading = ref(false);
    const pagination = reactive<Pagination>({ currentPage: 1, pageSize: 10, total: 0 });
    const searchParams = ref<Record<string, unknown>>({});

    const fetchData = async () => {
        loading.value = true;
        try {
            const params = {
                ...searchParams.value,
                page: pagination.currentPage,
                pageSize: pagination.pageSize,
            };
            const res = await fetchFn(params);
            tableData.value = res.data || [];
            pagination.total = tableData.value.length;
        } finally {
            loading.value = false;
        }
    };

    const handleSearch = (params: Record<string, unknown>) => {
        searchParams.value = { ...params };
        pagination.currentPage = 1;
        fetchData();
    };

    const handleReset = () => {
        searchParams.value = {};
        pagination.currentPage = 1;
        fetchData();
    };

    const handlePageChange = (page: number) => {
        pagination.currentPage = page;
        fetchData();
    };

    const handleSizeChange = (size: number) => {
        pagination.pageSize = size;
        pagination.currentPage = 1;
        fetchData();
    };

    const handleDelete = (id: string) => {
        tableData.value = tableData.value.filter((item: T) => (item as Record<string, unknown>).id !== id);
        pagination.total = tableData.value.length;
    };

    return {
        tableData,
        loading,
        pagination,
        searchParams,
        fetchData,
        handleSearch,
        handleReset,
        handlePageChange,
        handleSizeChange,
        handleDelete,
    };
}
