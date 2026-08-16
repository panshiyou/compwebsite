<template>
  <div>
    <div class="flex justify-between mb-4"><h3 class="text-xl font-bold">轮播图管理</h3><el-button type="primary" @click="openDialog()">新增轮播图</el-button></div>
    <el-table :data="list" border stripe>
      <el-table-column prop="id" label="ID" width="60" />
      <el-table-column prop="title" label="标题" />
      <el-table-column label="图片" width="120"><template #default="{row}"><img v-if="row.image" :src="row.image" class="h-12 object-cover rounded" /></template></el-table-column>
      <el-table-column prop="link" label="跳转链接" />
      <el-table-column prop="sort" label="排序" width="80" />
      <el-table-column label="状态" width="80"><template #default="{row}">{{ row.status === 1 ? '显示' : '隐藏' }}</template></el-table-column>
      <el-table-column label="操作" width="150">
        <template #default="{row}">
          <el-button size="small" @click="openDialog(row)">编辑</el-button>
          <el-button size="small" type="danger" @click="del(row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-dialog :title="form.id ? '编辑' : '新增'" v-model="visible" width="550px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="标题"><el-input v-model="form.title" /></el-form-item>
        <el-form-item label="图片">
          <div class="flex gap-2 items-start">
            <el-input v-model="form.image" placeholder="图片地址" class="flex-1" />
            <el-upload :show-file-list="false" :http-request="uploadImage" accept="image/*">
              <el-button type="primary" :loading="uploading">上传</el-button>
            </el-upload>
          </div>
          <img v-if="form.image" :src="form.image" class="mt-2 h-24 object-cover rounded border" />
        </el-form-item>
        <el-form-item label="跳转链接"><el-input v-model="form.link" /></el-form-item>
        <el-form-item label="排序"><el-input-number v-model="form.sort" :min="0" /></el-form-item>
        <el-form-item label="状态"><el-switch v-model="form.status" :active-value="1" :inactive-value="0" /></el-form-item>
      </el-form>
      <template #footer><el-button @click="visible=false">取消</el-button><el-button type="primary" @click="save">保存</el-button></template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted, reactive } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../../utils/request'

const list = ref([])
const visible = ref(false)
const uploading = ref(false)
const form = reactive({ title: '', image: '', link: '', sort: 0, status: 1 })

const uploadImage = async ({ file }) => {
  uploading.value = true
  try {
    const fd = new FormData(); fd.append('file', file)
    const res = await request.post('/admin/file/upload', fd)
    form.image = res.data.fileUrl
    ElMessage.success('上传成功')
  } finally { uploading.value = false }
}

const fetchList = async () => { const res = await request.get('/admin/banner/list'); list.value = res.data || [] }
const openDialog = (row = null) => {
  if (row) Object.assign(form, row)
  else Object.assign(form, { title: '', image: '', link: '', sort: 0, status: 1 })
  visible.value = true
}
const save = async () => { await request.post('/admin/banner/save', { ...form }); ElMessage.success('保存成功'); visible.value = false; fetchList() }
const del = async (id) => { await ElMessageBox.confirm('确认删除?', '提示', { type: 'warning' }); await request.delete('/admin/banner/delete/' + id); ElMessage.success('删除成功'); fetchList() }

onMounted(fetchList)
</script>
