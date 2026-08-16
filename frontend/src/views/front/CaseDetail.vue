<template>
  <div>
    <FrontHeader />
    <div class="container py-20 px-4 mt-14">
      <div v-if="detail" class="max-w-4xl mx-auto bg-white rounded-lg shadow-lg overflow-hidden">
        <img v-if="detail.cover" :src="detail.cover" :alt="detail.title" class="w-full h-64 object-cover" />
        <div class="p-8">
          <h1 class="text-3xl font-bold mb-6">{{ detail.title }}</h1>
          <div class="prose max-w-none" v-html="detail.content"></div>
          <div class="mt-8 text-gray-400 text-sm">发布时间: {{ detail.createTime }}</div>
          <router-link to="/case" class="inline-block mt-6 text-blue-600">&larr; 返回案例列表</router-link>
        </div>
      </div>
    </div>
    <FrontFooter :config="config" />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import request from '../../utils/request'
import FrontHeader from '../../components/FrontHeader.vue'
import FrontFooter from '../../components/FrontFooter.vue'

const route = useRoute()
const detail = ref(null)
const config = ref({})
onMounted(async () => {
  const id = route.params.id
  const [dRes, cRes] = await Promise.all([request.get('/case/' + id), request.get('/config/info')])
  detail.value = dRes.data
  config.value = cRes.data || {}
})
</script>
