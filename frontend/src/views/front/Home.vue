<template>
  <div class="home">
    <FrontHeader />

    <!-- Banner轮播 -->
    <div class="mt-14" style="background-color:#4d4a53">
      <el-carousel :interval="5000" arrow="always" class="home-banner">
        <el-carousel-item v-for="b in banners" :key="b.id">
          <div class="relative w-full h-full" style="background-color:#4d4a53">
            <img :src="b.image" :alt="b.title" class="w-full h-full object-cover block" />
            <div class="absolute inset-0 bg-black bg-opacity-30 flex flex-col items-center justify-center">
              <h2 class="text-3xl md:text-5xl font-bold mb-4 text-white">{{ b.title }}</h2>
              <p class="text-lg text-blue-200"></p>
            </div>
          </div>
        </el-carousel-item>
      </el-carousel>
    </div>

    <!-- 产品推荐 -->
    <section class="container py-16 px-4">
      <h2 class="text-3xl font-bold text-center mb-10">产品 / 解决方案</h2>
      <div class="grid grid-cols-1 md:grid-cols-3 gap-8">
        <div v-for="p in products" :key="p.id" class="bg-white rounded-lg shadow-lg overflow-hidden hover:shadow-xl transition">
          <div class="h-48 flex items-center justify-center overflow-hidden bg-gray-100">
            <img v-if="p.cover" :src="p.cover" :alt="p.name" class="w-full h-full object-cover" />
            <span v-else class="text-6xl text-white bg-gradient-to-br from-blue-500 to-purple-600 w-full h-full flex items-center justify-center">{{ p.name.charAt(0) }}</span>
          </div>
          <div class="p-6">
            <h3 class="text-xl font-semibold mb-2">{{ p.name }}</h3>
            <p class="text-gray-500 text-sm mb-4 line-clamp-2" v-text="stripHtml(p.content)"></p>
            <router-link :to="'/product/' + p.id" class="text-blue-600 font-medium">了解更多 &rarr;</router-link>
          </div>
        </div>
      </div>
    </section>

    <!-- 案例推荐 -->
    <section class="bg-gray-50 py-16">
      <div class="container px-4">
        <h2 class="text-3xl font-bold text-center mb-10">成功案例</h2>
        <div class="grid grid-cols-1 md:grid-cols-3 gap-8">
          <div v-for="c in cases" :key="c.id" class="bg-white rounded-lg shadow overflow-hidden hover:shadow-xl transition">
            <div class="h-48 flex items-center justify-center overflow-hidden bg-gray-100">
              <img v-if="c.cover" :src="c.cover" :alt="c.title" class="w-full h-full object-cover" />
              <span v-else class="text-2xl font-bold text-white bg-gradient-to-br from-green-500 to-teal-600 w-full h-full flex items-center justify-center">{{ c.title.substring(0, 10) }}</span>
            </div>
            <div class="p-6">
              <h3 class="text-lg font-semibold mb-2">{{ c.title }}</h3>
              <router-link :to="'/case/' + c.id" class="text-blue-600 font-medium">查看详情 &rarr;</router-link>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- 新闻动态 -->
    <section class="container py-16 px-4">
      <h2 class="text-3xl font-bold text-center mb-10">新闻动态</h2>
      <div class="grid grid-cols-1 md:grid-cols-3 gap-8">
        <div v-for="a in articles" :key="a.id" class="bg-white rounded-lg shadow p-6 hover:shadow-xl transition">
          <h3 class="text-lg font-semibold mb-2 line-clamp-2">{{ a.title }}</h3>
          <p class="text-gray-500 text-sm mb-3">{{ a.summary }}</p>
          <div class="flex justify-between items-center text-xs text-gray-400">
            <span>{{ a.createTime }}</span>
            <router-link :to="'/news/' + a.id" class="text-blue-600">阅读更多</router-link>
          </div>
        </div>
      </div>
    </section>

    <FrontFooter :config="config" />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '../../utils/request'
import FrontHeader from '../../components/FrontHeader.vue'
import FrontFooter from '../../components/FrontFooter.vue'

const banners = ref([])
const products = ref([])
const cases = ref([])
const articles = ref([])
const config = ref({})

// Strip HTML tags for plain-text preview
const stripHtml = (html) => {
  if (!html) return ''
  const div = document.createElement('div')
  div.innerHTML = html
  return div.textContent || div.innerText || ''
}

onMounted(async () => {
  const [homeRes, configRes] = await Promise.all([
    request.get('/home/data'),
    request.get('/config/info')
  ])
  if (homeRes.data) {
    banners.value = homeRes.data.banners || []
    products.value = homeRes.data.products || []
    cases.value = homeRes.data.cases || []
    articles.value = homeRes.data.articles || []
  }
  if (configRes.data) {
    config.value = configRes.data
  }
})
</script>
