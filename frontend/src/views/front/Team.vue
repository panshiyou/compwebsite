<template>
  <div>
    <FrontHeader />
    <div class="container py-20 px-4 mt-14">
      <h1 class="text-4xl font-bold text-center mb-10">核心团队</h1>
      <div class="grid grid-cols-1 md:grid-cols-3 gap-8 max-w-4xl mx-auto">
        <div v-for="t in members" :key="t.id" class="bg-white rounded-lg shadow-lg p-8 text-center hover:shadow-xl transition">
          <div class="w-24 h-24 rounded-full mx-auto mb-4 overflow-hidden bg-gray-100">
            <img v-if="t.avatar" :src="t.avatar" :alt="t.name" class="w-full h-full object-cover" />
            <span v-else class="bg-gradient-to-br from-blue-500 to-purple-600 w-full h-full flex items-center justify-center text-white text-3xl font-bold">{{ t.name.charAt(0) }}</span>
          </div>
          <h3 class="text-xl font-semibold">{{ t.name }}</h3>
          <p class="text-blue-600 font-medium mt-1">{{ t.post }}</p>
          <p class="text-gray-500 text-sm mt-3">{{ t.intro }}</p>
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

const members = ref([])
const config = ref({})
onMounted(async () => {
  const [tRes, cRes] = await Promise.all([request.get('/team/list'), request.get('/config/info')])
  members.value = tRes.data || []
  config.value = cRes.data || {}
})
</script>
