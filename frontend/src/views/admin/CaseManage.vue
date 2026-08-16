<template>
  <div>
    <div class="flex justify-between mb-4"><h3 class="text-xl font-bold">案例管理</h3><el-button type="primary" @click="$router.push('/admin/case/edit')">新增案例</el-button></div>
    <el-table :data="list" border stripe>
      <el-table-column prop="id" label="ID" width="60" /><el-table-column prop="title" label="案例名称" /><el-table-column prop="sort" label="排序" width="80" /><el-table-column label="状态" width="80"><template #default="{row}"><el-tag :type="row.status===1?'success':'info'">{{ row.status===1?'显示':'隐藏' }}</el-tag></template></el-table-column><el-table-column prop="createTime" label="创建时间" width="170" /><el-table-column label="操作" width="150"><template #default="{row}"><el-button size="small" @click="$router.push('/admin/case/edit/' + row.id)">编辑</el-button><el-button size="small" type="danger" @click="del(row.id)">删除</el-button></template></el-table-column>
    </el-table>
    <div class="mt-4 flex justify-center"><el-pagination background layout="prev, pager, next" :total="total" :page-size="size" v-model:current-page="page" @current-change="fetchList" /></div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../../utils/request'
const list = ref([]); const page = ref(1); const size = ref(10); const total = ref(0)
const fetchList = async () => { const res = await request.get('/admin/case/list', { params: { page: page.value, size: size.value } }); if (res.data) { list.value = res.data.records || []; total.value = res.data.total || 0 } }
const del = async (id) => { await ElMessageBox.confirm('确认删除?', '提示', { type: 'warning' }); await request.delete('/admin/case/delete/' + id); ElMessage.success('删除成功'); fetchList() }
onMounted(fetchList)
</script>
