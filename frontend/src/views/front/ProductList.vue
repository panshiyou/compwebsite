<template>
  <div>
    <FrontHeader />
    <div class="container py-20 px-4 mt-14">
      <h1 class="text-4xl font-bold text-center mb-10">产品 / 解决方案</h1>
      <div class="grid grid-cols-1 md:grid-cols-3 gap-8">
        <div v-for="p in products" :key="p.id" class="bg-white rounded-lg shadow-lg overflow-hidden hover:shadow-xl transition cursor-pointer" @click="$router.push('/product/' + p.id)">
          <div class="h-48 flex items-center justify-center overflow-hidden bg-gray-100">
            <img v-if="p.cover" :src="p.cover" :alt="p.name" class="w-full h-full object-cover" />
            <span v-else class="text-6xl text-white bg-gradient-to-br from-blue-500 to-purple-600 w-full h-full flex items-center justify-center">{{ p.name.charAt(0) }}</span>
          </div>
          <div class="p-6">
            <h3 class="text-xl font-semibold mb-2">{{ p.name }}</h3>
            <p class="text-gray-500 text-sm line-clamp-3" v-text="stripHtml(p.content)"></p>
          </div>
        </div>
      </div>
      <div v-if="products.length === 0" class="text-center text-gray-400 py-20">暂无产品</div>
    </div>
    <FrontFooter :config="config" />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '../../utils/request'
import FrontHeader from '../../components/FrontHeader.vue'
import FrontFooter from '../../components/FrontFooter.vue'

const products = ref([])
const config = ref({})

const stripHtml = (html) => {
  if (!html) return ''
  const div = document.createElement('div')
  div.innerHTML = html
  return div.textContent || div.innerText || ''
}

onMounted(async () => {
  const [pRes, cRes] = await Promise.all([request.get('/product/list'), request.get('/config/info')])
  products.value = pRes.data || []
  config.value = cRes.data || {}
})
</script>
