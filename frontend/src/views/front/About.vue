<template>
  <div>
    <FrontHeader />
    <div class="container py-20 px-4 mt-14">
      <h1 class="text-4xl font-bold text-center mb-8">关于我们</h1>
      <div class="max-w-3xl mx-auto bg-white rounded-lg shadow-lg p-8">
        <h2 class="text-2xl font-bold text-blue-600 mb-4">{{ config.company_name }}</h2>
        <p class="text-gray-600 leading-relaxed text-lg">{{ config.company_intro }}</p>
        <div class="mt-8 grid grid-cols-1 md:grid-cols-3 gap-6 text-center">
          <div class="p-6 bg-blue-50 rounded-lg">
            <div class="text-3xl font-bold text-blue-600">10+</div>
            <div class="text-gray-500 mt-2">年行业经验</div>
          </div>
          <div class="p-6 bg-blue-50 rounded-lg">
            <div class="text-3xl font-bold text-blue-600">200+</div>
            <div class="text-gray-500 mt-2">服务客户</div>
          </div>
          <div class="p-6 bg-blue-50 rounded-lg">
            <div class="text-3xl font-bold text-blue-600">50+</div>
            <div class="text-gray-500 mt-2">技术专利</div>
          </div>
        </div>
      </div>
    </div>
    <FrontFooter :config="config" />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '../../utils/request'
import FrontHeader from '../../components/FrontHeader.vue'
import FrontFooter from '../../components/FrontFooter.vue'

const config = ref({})
onMounted(async () => {
  const res = await request.get('/config/info')
  if (res.data) config.value = res.data
})
</script>
