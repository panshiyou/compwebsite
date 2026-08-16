<template>
  <div>
    <div class="flex justify-between mb-4"><h3 class="text-xl font-bold">团队管理</h3><el-button type="primary" @click="openDialog()">新增成员</el-button></div>
    <el-table :data="list" border stripe>
      <el-table-column prop="id" label="ID" width="60" /><el-table-column prop="name" label="姓名" /><el-table-column label="头像" width="100"><template #default="{row}"><img v-if="row.avatar" :src="row.avatar" class="h-10 w-10 rounded-full object-cover" /></template></el-table-column><el-table-column prop="post" label="职位" /><el-table-column prop="intro" label="简介" /><el-table-column prop="sort" label="排序" width="80" /><el-table-column label="操作" width="150"><template #default="{row}"><el-button size="small" @click="openDialog(row)">编辑</el-button><el-button size="small" type="danger" @click="del(row.id)">删除</el-button></template></el-table-column>
    </el-table>
    <el-dialog :title="form.id ? '编辑' : '新增'" v-model="visible" width="550px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="姓名"><el-input v-model="form.name" /></el-form-item>
        <el-form-item label="职位"><el-input v-model="form.post" /></el-form-item>
        <el-form-item label="头像">
          <div class="flex gap-2 items-start">
            <el-input v-model="form.avatar" placeholder="头像URL" class="flex-1" />
            <el-upload :show-file-list="false" :http-request="uploadAvatar" accept="image/*">
              <el-button type="primary" :loading="uploading">上传</el-button>
            </el-upload>
          </div>
          <img v-if="form.avatar" :src="form.avatar" class="mt-2 h-20 w-20 object-cover rounded-full border" />
        </el-form-item>
        <el-form-item label="简介"><el-input v-model="form.intro" type="textarea" :rows="3" /></el-form-item>
        <el-form-item label="排序"><el-input-number v-model="form.sort" :min="0" /></el-form-item>
      </el-form>
      <template #footer><el-button @click="visible=false">取消</el-button><el-button type="primary" @click="save">保存</el-button></template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted, reactive } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../../utils/request'
const list = ref([]); const visible = ref(false); const uploading = ref(false)
const form = reactive({ name: '', post: '', avatar: '', intro: '', sort: 0 })

const uploadAvatar = async ({ file }) => {
  uploading.value = true
  try {
    const fd = new FormData(); fd.append('file', file)
    const res = await request.post('/admin/file/upload', fd)
    form.avatar = res.data.fileUrl
    ElMessage.success('头像上传成功')
  } finally { uploading.value = false }
}

const fetchList = async () => { const res = await request.get('/admin/team/list'); list.value = res.data || [] }
const openDialog = (row = null) => { Object.assign(form, row || { name: '', post: '', avatar: '', intro: '', sort: 0 }); visible.value = true }
const save = async () => { await request.post('/admin/team/save', { ...form }); ElMessage.success('保存成功'); visible.value = false; fetchList() }
const del = async (id) => { await ElMessageBox.confirm('确认删除?', '提示', { type: 'warning' }); await request.delete('/admin/team/delete/' + id); ElMessage.success('删除成功'); fetchList() }
onMounted(fetchList)
</script>
