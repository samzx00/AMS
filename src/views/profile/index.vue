<template>
    <div class="container">
        <el-card shadow="hover">
            <template #header>
                <span>个人资料</span>
            </template>
            <el-descriptions :column="2" border>
                <el-descriptions-item label="用户名">{{ user.username }}</el-descriptions-item>
                <el-descriptions-item label="姓名">{{ user.realName }}</el-descriptions-item>
                <el-descriptions-item label="手机号">{{ user.phone }}</el-descriptions-item>
                <el-descriptions-item label="邮箱">{{ user.email }}</el-descriptions-item>
                <el-descriptions-item label="所属部门">{{ user.departmentName }}</el-descriptions-item>
                <el-descriptions-item label="角色">{{ user.roleNames?.join('、') }}</el-descriptions-item>
                <el-descriptions-item label="注册时间">{{ user.createdAt }}</el-descriptions-item>
            </el-descriptions>
        </el-card>

        <el-card shadow="hover" style="margin-top: 20px;">
            <template #header>
                <span>修改密码</span>
            </template>
            <el-form :model="passwordForm" label-width="100px" style="max-width: 400px;">
                <el-form-item label="原密码" required>
                    <el-input v-model="passwordForm.oldPassword" type="password" />
                </el-form-item>
                <el-form-item label="新密码" required>
                    <el-input v-model="passwordForm.newPassword" type="password" />
                </el-form-item>
                <el-form-item label="确认密码" required>
                    <el-input v-model="passwordForm.confirmPassword" type="password" />
                </el-form-item>
                <el-form-item>
                    <el-button type="primary" @click="handleChangePassword">修改密码</el-button>
                </el-form-item>
            </el-form>
        </el-card>
    </div>
</template>

<script setup lang="ts" name="profile">
import { reactive, onMounted } from 'vue';
import { ElMessage } from 'element-plus';
import { getUserList } from '@/api/modules/user';
import type { User } from '@/types/user';

const user = reactive<Partial<User>>({
    username: '',
    realName: '',
    email: '',
    phone: '',
    departmentName: '',
    roleNames: [],
    createdAt: '',
});

const passwordForm = reactive({
    oldPassword: '',
    newPassword: '',
    confirmPassword: '',
});

onMounted(async () => {
    const res = await getUserList();
    const list = res.data || [];
    const username = localStorage.getItem('vuems_name');
    const currentUser = list.find((u: User) => u.username === username);
    if (currentUser) {
        Object.assign(user, currentUser);
    }
});

const handleChangePassword = () => {
    if (!passwordForm.oldPassword || !passwordForm.newPassword || !passwordForm.confirmPassword) {
        ElMessage.warning('请填写完整');
        return;
    }
    if (passwordForm.newPassword !== passwordForm.confirmPassword) {
        ElMessage.warning('两次密码不一致');
        return;
    }
    ElMessage.success('密码修改成功');
    passwordForm.oldPassword = '';
    passwordForm.newPassword = '';
    passwordForm.confirmPassword = '';
};
</script>
