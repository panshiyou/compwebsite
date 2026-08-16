<template>
  <div>
    <FrontHeader />
    <div class="container py-20 px-4 mt-14">
      <h1 class="text-4xl font-bold text-center mb-10">联系我们</h1>
      <div class="max-w-4xl mx-auto grid grid-cols-1 md:grid-cols-2 gap-8">
        <div class="bg-white rounded-lg shadow-lg p-8">
          <h2 class="text-2xl font-bold mb-6">联系方式</h2>
          <div class="space-y-4 text-gray-600">
            <p><strong>公司名称:</strong> {{ config.company_name }}</p>
            <p><strong>电话:</strong> {{ config.contact_phone }}</p>
            <p><strong>邮箱:</strong> {{ config.contact_email }}</p>
            <p><strong>地址:</strong> {{ config.contact_address }}</p>
          </div>
        </div>
        <div class="bg-white rounded-lg shadow-lg p-8">
          <h2 class="text-2xl font-bold mb-6">在线留言</h2>
          <el-form :model="form" label-width="60px" @submit.prevent="submitForm">
            <el-form-item label="姓名" required>
              <el-input v-model="form.name" placeholder="请输入姓名" />
            </el-form-item>
            <el-form-item label="电话">
              <el-input v-model="form.phone" placeholder="请输入电话" />
            </el-form-item>
            <el-form-item label="邮箱">
              <el-input v-model="form.email" placeholder="请输入邮箱" />
            </el-form-item>
            <el-form-item label="留言" required>
              <el-input v-model="form.content" type="textarea" :rows="4" placeholder="请输入留言内容" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="submitForm" :loading="submitting">提交留言</el-button>
            </el-form-item>
          </el-form>
        </div>
      </div>
    </div>
    <FrontFooter :config="config" />
  </div>
</template>

<script setup>
import { ref, onMounted, reactive } from 'vue'
import { ElMessage } from 'element-plus'
import request from '../../utils/request'
import FrontHeader from '../../components/FrontHeader.vue'
import FrontFooter from '../../components/FrontFooter.vue'

const config = ref({})
const form = reactive({ name: '', phone: '', email: '', content: '' })
const submitting = ref(false)

const submitForm = async () => {
  if (!form.name || !form.content) {
    ElMessage.warning('请填写姓名和留言内容')
    return
  }
  submitting.value = true
  try {
    await request.post('/message/submit', form)
    ElMessage.success('留言提交成功')
    form.name = ''; form.phone = ''; form.email = ''; form.content = ''
  } finally {
    submitting.value = false
  }
}

onMounted(async () => {
  const res = await request.get('/config/info')
  if (res.data) config.value = res.data
})
</script>
