<template>
  <div class="admin-layout">
    <el-container class="min-h-screen">
      <el-aside width="220px" class="bg-gray-900 text-white">
        <div class="p-4 text-xl font-bold border-b border-gray-700">后台管理</div>
        <el-menu :default-active="activeMenu" background-color="#1a1a2e" text-color="#ccc" active-text-color="#409EFF" router class="border-r-0">
          <el-menu-item index="/admin"><el-icon><DataAnalysis /></el-icon>控制台</el-menu-item>
          <el-menu-item index="/admin/banner"><el-icon><Picture /></el-icon>轮播图管理</el-menu-item>
          <el-menu-item index="/admin/category"><el-icon><Collection /></el-icon>文章分类管理</el-menu-item>
          <el-menu-item index="/admin/article"><el-icon><Document /></el-icon>文章管理</el-menu-item>
          <el-menu-item index="/admin/product"><el-icon><Goods /></el-icon>产品管理</el-menu-item>
          <el-menu-item index="/admin/case"><el-icon><FolderOpened /></el-icon>案例管理</el-menu-item>
          <el-menu-item index="/admin/team"><el-icon><UserFilled /></el-icon>团队管理</el-menu-item>
          <el-menu-item index="/admin/config"><el-icon><Setting /></el-icon>系统配置</el-menu-item>
          <el-menu-item index="/admin/message"><el-icon><Message /></el-icon>留言管理</el-menu-item>
          <el-menu-item index="/admin/file"><el-icon><Folder /></el-icon>文件管理</el-menu-item>
          <el-menu-item index="/admin/admins"><el-icon><Lock /></el-icon>管理员管理</el-menu-item>
        </el-menu>
      </el-aside>
      <el-container>
        <el-header class="bg-white shadow-sm flex items-center justify-between px-6">
          <span class="text-lg font-semibold">欢迎, {{ nickname }}</span>
          <div class="flex gap-4">
            <router-link to="/" target="_blank" class="text-blue-600 text-sm">查看前台</router-link>
            <el-button size="small" @click="logout">退出登录</el-button>
          </div>
        </el-header>
        <el-main class="bg-gray-50">
          <router-view />
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script setup>
import { computed, ref } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import {
  DataAnalysis, Picture, Collection, Document, Goods,
  FolderOpened, UserFilled, Setting, Message, Folder, Lock
} from '@element-plus/icons-vue'

const router = useRouter()
const route = useRoute()
const activeMenu = computed(() => route.path)
const nickname = ref(localStorage.getItem('admin_nickname') || '管理员')

const logout = () => {
  localStorage.removeItem('admin_token')
  localStorage.removeItem('admin_nickname')
  router.push('/admin/login')
}
</script>
