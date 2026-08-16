<template>
  <div>
    <div class="flex justify-between mb-4"><h3 class="text-xl font-bold">管理员管理</h3><el-button type="primary" @click="openDialog()">新增管理员</el-button></div>
    <el-table :data="list" border stripe>
      <el-table-column prop="id" label="ID" width="60" /><el-table-column prop="username" label="账号" /><el-table-column prop="nickname" label="昵称" /><el-table-column label="状态" width="80"><template #default="{row}"><el-tag :type="row.status===1?'success':'danger'">{{ row.status===1?'正常':'禁用' }}</el-tag></template></el-table-column><el-table-column prop="createTime" label="创建时间" width="170" /><el-table-column label="操作" width="150"><template #default="{row}"><el-button size="small" @click="openDialog(row)">编辑</el-button><el-button size="small" type="danger" @click="del(row.id)">删除</el-button></template></el-table-column>
    </el-table>
    <el-dialog :title="form.id ? '编辑' : '新增'" v-model="visible" width="450px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="账号"><el-input v-model="form.username" /></el-form-item>
        <el-form-item label="密码"><el-input v-model="form.password" placeholder="留空则不修改" /></el-form-item>
        <el-form-item label="昵称"><el-input v-model="form.nickname" /></el-form-item>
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
const list = ref([]); const visible = ref(false); const form = reactive({ username: '', password: '', nickname: '', status: 1 })
const fetchList = async () => { const res = await request.get('/admin/admin/list'); if (res.data) list.value = res.data.records || [] }
const openDialog = (row = null) => { Object.assign(form, row || { username: '', password: '', nickname: '', status: 1 }); if (form.password) form.password = ''; visible.value = true }
const save = async () => {
  if (!form.username) { ElMessage.warning('请输入账号'); return }
  if (!form.id && !form.password) { ElMessage.warning('请输入密码'); return }
  await request.post('/admin/admin/save', { ...form }); ElMessage.success('保存成功'); visible.value = false; fetchList()
}
const del = async (id) => { await ElMessageBox.confirm('确认删除?', '提示', { type: 'warning' }); await request.delete('/admin/admin/delete/' + id); ElMessage.success('删除成功'); fetchList() }
onMounted(fetchList)
</script>
