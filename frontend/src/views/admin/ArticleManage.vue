<template>
  <div>
    <div class="flex justify-between mb-4"><h3 class="text-xl font-bold">文章管理</h3><el-button type="primary" @click="$router.push('/admin/article/edit')">发布文章</el-button></div>
    <div class="flex gap-4 mb-4">
      <el-select v-model="categoryId" placeholder="分类筛选" clearable @change="fetchList" style="width:180px"><el-option v-for="c in categories" :key="c.id" :label="c.name" :value="c.id" /></el-select>
      <el-input v-model="keyword" placeholder="搜索标题" clearable @input="fetchList" style="width:250px" />
    </div>
    <el-table :data="list" border stripe>
      <el-table-column prop="id" label="ID" width="60" /><el-table-column prop="title" label="标题" /><el-table-column label="分类" width="100"><template #default="{row}">{{ getCatName(row.categoryId) }}</template></el-table-column><el-table-column prop="author" label="作者" width="100" /><el-table-column prop="click" label="浏览" width="80" /><el-table-column label="状态" width="80"><template #default="{row}"><el-tag :type="row.status===1?'success':'info'">{{ row.status===1?'发布':'草稿' }}</el-tag></template></el-table-column><el-table-column prop="createTime" label="创建时间" width="170" /><el-table-column label="操作" width="180" fixed="right"><template #default="{row}"><el-button size="small" @click="$router.push('/admin/article/edit/' + row.id)">编辑</el-button><el-button size="small" type="danger" @click="del(row.id)">删除</el-button></template></el-table-column>
    </el-table>
    <div class="mt-4 flex justify-center"><el-pagination background layout="prev, pager, next" :total="total" :page-size="size" v-model:current-page="page" @current-change="fetchList" /></div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../../utils/request'

const list = ref([])
const categories = ref([])
const page = ref(1); const size = ref(10); const total = ref(0)
const categoryId = ref(null); const keyword = ref('')

const getCatName = (id) => { const c = categories.value.find(x => x.id === id); return c ? c.name : '-' }

const fetchList = async () => {
  const res = await request.get('/admin/article/list', { params: { page: page.value, size: size.value, categoryId: categoryId.value, keyword: keyword.value } })
  if (res.data) { list.value = res.data.records || []; total.value = res.data.total || 0 }
}
const del = async (id) => { await ElMessageBox.confirm('确认删除?', '提示', { type: 'warning' }); await request.delete('/admin/article/delete/' + id); ElMessage.success('删除成功'); fetchList() }
onMounted(async () => {
  const catRes = await request.get('/admin/category/list')
  categories.value = catRes.data || []
  fetchList()
})
</script>
