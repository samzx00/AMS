import { createApp } from 'vue';
import { createPinia } from 'pinia';
import * as ElementPlusIconsVue from '@element-plus/icons-vue';
import App from './App.vue';
import router from './router';
import { usePermissStore } from './store/permiss';
import 'element-plus/dist/index.css';
import './assets/css/icon.css';

const app = createApp(App);
app.use(createPinia());
app.use(router);

// 注册elementplus图标
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
    app.component(key, component);
}

// 自定义权限指令 — 支持单值 'dashboard' 或数组 ['super_admin', 'asset_admin']
const permiss = usePermissStore();
app.directive('permiss', {
    mounted(el, binding) {
        if (!binding.value) return;
        const keys: string[] = permiss.key;
        if (Array.isArray(binding.value)) {
            // 数组中任一命中即显示
            if (!binding.value.some((v: string) => keys.includes(v))) {
                el['hidden'] = true;
            }
        } else {
            if (!keys.includes(String(binding.value))) {
                el['hidden'] = true;
            }
        }
    },
});

app.mount('#app');
