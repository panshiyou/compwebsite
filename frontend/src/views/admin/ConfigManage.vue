<template>
  <div>
    <h3 class="text-xl font-bold mb-6">系统配置</h3>
    <el-table :data="list" border stripe>
      <el-table-column prop="id" label="ID" width="60" /><el-table-column prop="configName" label="配置说明" /><el-table-column prop="configKey" label="配置键" /><el-table-column prop="configValue" label="配置值" /><el-table-column label="操作" width="100"><template #default="{row}"><el-button size="small" @click="openDialog(row)">编辑</el-button></template></el-table-column>
    </el-table>
    <el-dialog title="编辑配置" v-model="visible" width="500px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="配置说明"><el-input v-model="form.configName" disabled /></el-form-item>
        <el-form-item label="配置键"><el-input v-model="form.configKey" disabled /></el-form-item>
        <el-form-item label="配置值"><el-input v-model="form.configValue" type="textarea" :rows="4" /></el-form-item>
      </el-form>
      <template #footer><el-button @click="visible=false">取消</el-button><el-button type="primary" @click="save">保存</el-button></template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted, reactive } from 'vue'
import { ElMessage } from 'element-plus'
import request from '../../utils/request'
const list = ref([]); const visible = ref(false); const form = reactive({ configKey: '', configValue: '', configName: '' })
const fetchList = async () => { const res = await request.get('/admin/config/list'); list.value = res.data || [] }
const openDialog = (row) => { Object.assign(form, row); visible.value = true }
const save = async () => { await request.post('/admin/config/save', { ...form }); ElMessage.success('保存成功'); visible.value = false; fetchList() }
onMounted(fetchList)
</script>
