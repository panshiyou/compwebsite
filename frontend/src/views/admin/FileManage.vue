<template>
  <div>
    <div class="flex justify-between mb-4"><h3 class="text-xl font-bold">文件管理</h3><el-upload :show-file-list="false" :http-request="uploadFile" accept="*"><el-button type="primary">上传文件</el-button></el-upload></div>
    <el-table :data="list" border stripe>
      <el-table-column prop="id" label="ID" width="60" /><el-table-column prop="originalName" label="文件名" /><el-table-column prop="fileUrl" label="访问地址" /><el-table-column label="大小" width="100"><template #default="{row}">{{ formatSize(row.fileSize) }}</template></el-table-column><el-table-column prop="createTime" label="上传时间" width="170" /><el-table-column label="操作" width="100"><template #default="{row}"><el-button size="small" type="danger" @click="del(row.id)">删除</el-button></template></el-table-column>
    </el-table>
    <div class="mt-4 flex justify-center"><el-pagination background layout="prev, pager, next" :total="total" :page-size="size" v-model:current-page="page" @current-change="fetchList" /></div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../../utils/request'
const list = ref([]); const page = ref(1); const size = ref(10); const total = ref(0)
const fetchList = async () => { const res = await request.get('/admin/file/list', { params: { page: page.value, size: size.value } }); if (res.data) { list.value = res.data.records || []; total.value = res.data.total || 0 } }
const formatSize = (size) => { if (!size) return '0 B'; if (size < 1024) return size + ' B'; if (size < 1024*1024) return (size/1024).toFixed(1) + ' KB'; return (size/(1024*1024)).toFixed(1) + ' MB' }
const uploadFile = async ({ file }) => { const fd = new FormData(); fd.append('file', file); await request.post('/admin/file/upload', fd); ElMessage.success('上传成功'); fetchList() }
const del = async (id) => { await ElMessageBox.confirm('确认删除?', '提示', { type: 'warning' }); await request.delete('/admin/file/delete/' + id); ElMessage.success('删除成功'); fetchList() }
onMounted(fetchList)
</script>
