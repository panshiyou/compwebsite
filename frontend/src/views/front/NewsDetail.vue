<template>
  <div>
    <FrontHeader />
    <div class="container py-20 px-4 mt-14">
      <div v-if="article" class="max-w-4xl mx-auto bg-white rounded-lg shadow-lg overflow-hidden">
        <img v-if="article.cover" :src="article.cover" :alt="article.title" class="w-full h-64 object-cover" />
        <div class="p-8">
          <h1 class="text-3xl font-bold mb-4">{{ article.title }}</h1>
          <div class="flex gap-4 text-sm text-gray-400 mb-6">
            <span>作者: {{ article.author }}</span>
            <span>浏览: {{ article.click }}</span>
            <span>{{ article.createTime }}</span>
          </div>
          <div class="prose max-w-none" v-html="article.content"></div>
          <router-link to="/news" class="inline-block mt-8 text-blue-600">&larr; 返回新闻列表</router-link>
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
const article = ref(null)
const config = ref({})
onMounted(async () => {
  const id = route.params.id
  const [aRes, cRes] = await Promise.all([request.get('/article/' + id), request.get('/config/info')])
  article.value = aRes.data
  config.value = cRes.data || {}
})
</script>
