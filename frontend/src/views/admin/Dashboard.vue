<template>
  <div>
    <h3 class="text-2xl font-bold mb-6">控制台</h3>
    <div class="grid grid-cols-1 md:grid-cols-5 gap-4">
      <div class="bg-white rounded-lg shadow p-6 text-center"><div class="text-3xl font-bold text-blue-600">{{ data.articleCount }}</div><div class="text-gray-500 mt-2">文章总数</div></div>
      <div class="bg-white rounded-lg shadow p-6 text-center"><div class="text-3xl font-bold text-green-600">{{ data.productCount }}</div><div class="text-gray-500 mt-2">产品总数</div></div>
      <div class="bg-white rounded-lg shadow p-6 text-center"><div class="text-3xl font-bold text-purple-600">{{ data.caseCount }}</div><div class="text-gray-500 mt-2">案例总数</div></div>
      <div class="bg-white rounded-lg shadow p-6 text-center"><div class="text-3xl font-bold text-orange-600">{{ data.messageCount }}</div><div class="text-gray-500 mt-2">留言总数</div></div>
      <div class="bg-white rounded-lg shadow p-6 text-center"><div class="text-3xl font-bold text-red-600">{{ data.unreadMessageCount }}</div><div class="text-gray-500 mt-2">未读留言</div></div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, reactive } from 'vue'
import request from '../../utils/request'
const data = reactive({ articleCount: 0, productCount: 0, caseCount: 0, messageCount: 0, unreadMessageCount: 0 })
onMounted(async () => {
  const res = await request.get('/admin/dashboard')
  if (res.data) Object.assign(data, res.data)
})
</script>
