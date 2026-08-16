<template>
  <div>
    <FrontHeader />
    <div class="container py-20 px-4 mt-14">
      <div v-if="product" class="max-w-4xl mx-auto bg-white rounded-lg shadow-lg overflow-hidden">
        <img v-if="product.cover" :src="product.cover" :alt="product.name" class="w-full h-64 object-cover" />
        <div class="p-8">
          <h1 class="text-3xl font-bold mb-6">{{ product.name }}</h1>
          <div class="prose max-w-none" v-html="product.content"></div>
          <div class="mt-8 text-gray-400 text-sm">发布时间: {{ product.createTime }}</div>
          <router-link to="/product" class="inline-block mt-6 text-blue-600">&larr; 返回产品列表</router-link>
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
const product = ref(null)
const config = ref({})
onMounted(async () => {
  const id = route.params.id
  const [pRes, cRes] = await Promise.all([request.get('/product/' + id), request.get('/config/info')])
  product.value = pRes.data
  config.value = cRes.data || {}
})
</script>
