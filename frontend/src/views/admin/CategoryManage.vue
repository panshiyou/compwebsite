<template>
  <div>
    <div class="flex justify-between mb-4"><h3 class="text-xl font-bold">文章分类管理</h3><el-button type="primary" @click="openDialog()">新增分类</el-button></div>
    <el-table :data="list" border stripe><el-table-column prop="id" label="ID" width="80" /><el-table-column prop="name" label="分类名称" /><el-table-column prop="sort" label="排序" width="100" /><el-table-column label="操作" width="150"><template #default="{row}"><el-button size="small" @click="openDialog(row)">编辑</el-button><el-button size="small" type="danger" @click="del(row.id)">删除</el-button></template></el-table-column></el-table>
    <el-dialog :title="form.id ? '编辑' : '新增'" v-model="visible" width="400px">
      <el-form :model="form" label-width="80px"><el-form-item label="名称"><el-input v-model="form.name" /></el-form-item><el-form-item label="排序"><el-input-number v-model="form.sort" :min="0" /></el-form-item></el-form>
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
const form = reactive({ name: '', sort: 0 })

const fetchList = async () => { const res = await request.get('/admin/category/list'); list.value = res.data || [] }
const openDialog = (row = null) => { Object.assign(form, row || { name: '', sort: 0 }); visible.value = true }
const save = async () => { await request.post('/admin/category/save', { ...form }); ElMessage.success('保存成功'); visible.value = false; fetchList() }
const del = async (id) => { await ElMessageBox.confirm('确认删除?', '提示', { type: 'warning' }); await request.delete('/admin/category/delete/' + id); ElMessage.success('删除成功'); fetchList() }
onMounted(fetchList)
</script>
