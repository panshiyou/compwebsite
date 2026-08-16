<template>
  <div>
    <h3 class="text-xl font-bold mb-6">留言管理</h3>
    <el-table :data="list" border stripe>
      <el-table-column label="状态" width="80"><template #default="{row}"><el-tag :type="row.readStatus===0?'danger':'info'">{{ row.readStatus===0?'未读':'已读' }}</el-tag></template></el-table-column>
      <el-table-column prop="name" label="姓名" width="100" /><el-table-column prop="phone" label="电话" width="130" /><el-table-column prop="email" label="邮箱" width="180" /><el-table-column prop="content" label="留言内容" /><el-table-column prop="createTime" label="时间" width="170" /><el-table-column label="操作" width="150"><template #default="{row}"><el-button v-if="row.readStatus===0" size="small" type="success" @click="markRead(row.id)">标为已读</el-button><el-button size="small" type="danger" @click="del(row.id)">删除</el-button></template></el-table-column>
    </el-table>
    <div class="mt-4 flex justify-center"><el-pagination background layout="prev, pager, next" :total="total" :page-size="size" v-model:current-page="page" @current-change="fetchList" /></div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../../utils/request'
const list = ref([]); const page = ref(1); const size = ref(10); const total = ref(0)
const fetchList = async () => { const res = await request.get('/admin/message/list', { params: { page: page.value, size: size.value } }); if (res.data) { list.value = res.data.records || []; total.value = res.data.total || 0 } }
const markRead = async (id) => { await request.put('/admin/message/read/' + id); ElMessage.success('已标记'); fetchList() }
const del = async (id) => { await ElMessageBox.confirm('确认删除?', '提示', { type: 'warning' }); await request.delete('/admin/message/delete/' + id); ElMessage.success('删除成功'); fetchList() }
onMounted(fetchList)
</script>
