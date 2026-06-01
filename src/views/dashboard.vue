<template>
    <div>
        <!-- 资产统计卡片 -->
        <el-row :gutter="20" class="mgb20">
            <el-col :span="6">
                <el-card shadow="hover" body-class="card-body">
                    <el-icon class="card-icon bg1"><Box /></el-icon>
                    <div class="card-content">
                        <countup class="card-num color1" :end="stats.total" />
                        <div>资产总数</div>
                    </div>
                </el-card>
            </el-col>
            <el-col :span="6">
                <el-card shadow="hover" body-class="card-body">
                    <el-icon class="card-icon bg2"><CircleCheckFilled /></el-icon>
                    <div class="card-content">
                        <countup class="card-num color2" :end="stats.inUse" />
                        <div>在用资产</div>
                    </div>
                </el-card>
            </el-col>
            <el-col :span="6">
                <el-card shadow="hover" body-class="card-body">
                    <el-icon class="card-icon bg3"><WarningFilled /></el-icon>
                    <div class="card-content">
                        <countup class="card-num color3" :end="stats.repairing" />
                        <div>维修中</div>
                    </div>
                </el-card>
            </el-col>
            <el-col :span="6">
                <el-card shadow="hover" body-class="card-body">
                    <el-icon class="card-icon bg4"><RemoveFilled /></el-icon>
                    <div class="card-content">
                        <countup class="card-num color4" :end="stats.scrapped" />
                        <div>已报废</div>
                    </div>
                </el-card>
            </el-col>
        </el-row>

        <!-- 图表区 -->
        <el-row :gutter="20" class="mgb20">
            <el-col :span="12">
                <el-card shadow="hover">
                    <div class="card-header">
                        <p class="card-header-title">资产状态分布</p>
                    </div>
                    <v-chart class="chart" :option="statusChartOpt" />
                </el-card>
            </el-col>
            <el-col :span="12">
                <el-card shadow="hover">
                    <div class="card-header">
                        <p class="card-header-title">部门资产统计</p>
                    </div>
                    <v-chart class="chart" :option="deptChartOpt" />
                </el-card>
            </el-col>
        </el-row>

        <!-- 最新资产列表 -->
        <el-row :gutter="20">
            <el-col :span="24">
                <el-card shadow="hover">
                    <div class="card-header">
                        <p class="card-header-title">最新入库资产</p>
                    </div>
                    <el-table :data="recentAssets" border style="width: 100%">
                        <el-table-column prop="id" label="资产编号" width="180" />
                        <el-table-column prop="name" label="资产名称" />
                        <el-table-column prop="categoryName" label="分类" />
                        <el-table-column prop="departmentName" label="所属部门" />
                        <el-table-column prop="custodianName" label="保管人" width="100" />
                        <el-table-column prop="status" label="状态" width="100">
                            <template #default="{ row }">
                                <el-tag :type="getAssetStatusTagType(row.status)">
                                    {{ getAssetStatusText(row.status) }}
                                </el-tag>
                            </template>
                        </el-table-column>
                        <el-table-column prop="purchaseDate" label="购置日期" width="120" />
                    </el-table>
                </el-card>
            </el-col>
        </el-row>
    </div>
</template>

<script setup lang="ts" name="dashboard">
import { ref, reactive, onMounted } from 'vue';
import countup from '@/components/countup.vue';
import { Box, CircleCheckFilled, WarningFilled, RemoveFilled } from '@element-plus/icons-vue';
import VChart from 'vue-echarts';
import { use, registerMap } from 'echarts/core';
import { BarChart, LineChart, PieChart } from 'echarts/charts';
import { GridComponent, TooltipComponent, LegendComponent, TitleComponent } from 'echarts/components';
import { CanvasRenderer } from 'echarts/renderers';
import { getAssetList } from '@/api/modules/asset';
import type { Asset } from '@/types/asset';
import { getAssetStatusText, getAssetStatusTagType } from '@/composables/useAsset';

use([CanvasRenderer, BarChart, LineChart, PieChart, GridComponent, TooltipComponent, LegendComponent, TitleComponent]);

const stats = reactive({ total: 0, inUse: 0, repairing: 0, scrapped: 0 });
const recentAssets = ref<Asset[]>([]);

const statusChartOpt = ref({});
const deptChartOpt = ref({});

onMounted(async () => {
    const res = await getAssetList();
    const list: Asset[] = res.data || [];

    stats.total = list.length;
    stats.inUse = list.filter((a) => a.status === 'in_use').length;
    stats.repairing = list.filter((a) => a.status === 'repairing').length;
    stats.scrapped = list.filter((a) => a.status === 'scrapped').length;

    recentAssets.value = list.slice(0, 5);

    // 资产状态饼图
    statusChartOpt.value = {
        tooltip: { trigger: 'item' },
        legend: { bottom: '0%' },
        series: [{
            type: 'pie',
            radius: ['40%', '70%'],
            data: [
                { value: stats.inUse, name: '在用' },
                { value: list.filter((a) => a.status === 'idle').length, name: '闲置' },
                { value: stats.repairing, name: '维修中' },
                { value: stats.scrapped, name: '已报废' },
                { value: list.filter((a) => a.status === 'transferred').length, name: '已调拨' },
            ].filter((d) => d.value > 0),
        }],
    };

    // 部门资产柱状图
    const deptMap = new Map<string, number>();
    list.forEach((a) => {
        deptMap.set(a.departmentName, (deptMap.get(a.departmentName) || 0) + 1);
    });
    deptChartOpt.value = {
        tooltip: { trigger: 'axis' },
        xAxis: { type: 'category', data: [...deptMap.keys()] },
        yAxis: { type: 'value' },
        series: [{ type: 'bar', data: [...deptMap.values()], itemStyle: { color: '#409eff' } }],
    };
});
</script>

<style>
.card-body {
    display: flex;
    align-items: center;
    height: 100px;
    padding: 0;
}
</style>
<style scoped>
.card-content {
    flex: 1;
    text-align: center;
    font-size: 14px;
    color: #999;
    padding: 0 20px;
}
.card-num {
    font-size: 30px;
}
.card-icon {
    font-size: 50px;
    width: 100px;
    height: 100px;
    text-align: center;
    line-height: 100px;
    color: #fff;
}
.bg1 { background: #2d8cf0; }
.bg2 { background: #64d572; }
.bg3 { background: #f25e43; }
.bg4 { background: #e9a745; }
.color1 { color: #2d8cf0; }
.color2 { color: #64d572; }
.color3 { color: #f25e43; }
.color4 { color: #e9a745; }
.chart {
    width: 100%;
    height: 380px;
}
.card-header {
    padding-left: 10px;
    margin-bottom: 20px;
}
.card-header-title {
    font-size: 18px;
    font-weight: bold;
    margin-bottom: 5px;
}
</style>
