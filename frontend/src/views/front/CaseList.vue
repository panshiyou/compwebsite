<template>
  <div>
    <FrontHeader />
    <div class="container py-20 px-4 mt-14">
      <h1 class="text-4xl font-bold text-center mb-10">成功案例</h1>
      <div class="grid grid-cols-1 md:grid-cols-3 gap-8">
        <div v-for="c in cases" :key="c.id" class="bg-white rounded-lg shadow-lg overflow-hidden hover:shadow-xl transition cursor-pointer" @click="$router.push('/case/' + c.id)">
          <div class="h-48 flex items-center justify-center overflow-hidden bg-gray-100">
            <img v-if="c.cover" :src="c.cover" :alt="c.title" class="w-full h-full object-cover" />
            <span v-else class="text-2xl font-bold text-white bg-gradient-to-br from-green-500 to-teal-600 w-full h-full flex items-center justify-center p-4 text-center">{{ c.title }}</span>
          </div>
          <div class="p-6">
            <h3 class="text-lg font-semibold line-clamp-2">{{ c.title }}</h3>
            <p class="text-sm text-gray-400 mt-2">{{ c.createTime }}</p>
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

const cases = ref([])
const config = ref({})
onMounted(async () => {
  const [cRes, cfgRes] = await Promise.all([request.get('/case/list'), request.get('/config/info')])
  cases.value = cRes.data || []
  config.value = cfgRes.data || {}
})
</script>
