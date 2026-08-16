<template>
  <div>
    <FrontHeader />
    <div class="container py-20 px-4 mt-14">
      <h1 class="text-4xl font-bold text-center mb-10">新闻资讯</h1>
      <div class="flex gap-4 mb-8 justify-center flex-wrap">
        <el-button v-for="c in categories" :key="c.id" :type="activeCat === c.id ? 'primary' : ''" @click="activeCat = c.id; fetchList()" size="small">{{ c.name }}</el-button>
        <el-button :type="activeCat === null ? 'primary' : ''" @click="activeCat = null; fetchList()" size="small">全部</el-button>
      </div>
      <div class="grid grid-cols-1 md:grid-cols-3 gap-6">
        <div v-for="a in articles" :key="a.id" class="bg-white rounded-lg shadow overflow-hidden hover:shadow-xl transition cursor-pointer" @click="$router.push('/news/' + a.id)">
          <div class="h-40 flex items-center justify-center overflow-hidden bg-gray-100">
            <img v-if="a.cover" :src="a.cover" :alt="a.title" class="w-full h-full object-cover" />
            <span v-else class="text-4xl text-white bg-gradient-to-br from-blue-500 to-purple-600 w-full h-full flex items-center justify-center">{{ a.title.charAt(0) }}</span>
          </div>
          <div class="p-6">
            <h3 class="text-lg font-semibold mb-2 line-clamp-2">{{ a.title }}</h3>
            <p class="text-gray-500 text-sm mb-3 line-clamp-3">{{ a.summary }}</p>
            <div class="flex justify-between text-xs text-gray-400">
              <span>{{ a.author }}</span>
              <span>{{ a.createTime }}</span>
            </div>
          </div>
        </div>
      </div>
      <div class="mt-8 flex justify-center">
        <el-pagination background layout="prev, pager, next" :total="total" :page-size="size" v-model:current-page="page" @current-change="fetchList" />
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

const articles = ref([])
const categories = ref([])
const config = ref({})
const page = ref(1)
const size = ref(9)
const total = ref(0)
const activeCat = ref(null)

const fetchList = async () => {
  const res = await request.get('/article/list', { params: { page: page.value, size: size.value, categoryId: activeCat.value } })
  if (res.data) {
    articles.value = res.data.records || []
    total.value = res.data.total || 0
  }
}

onMounted(async () => {
  const [catRes, cfgRes] = await Promise.all([
    request.get('/category/list'),
    request.get('/config/info')
  ])
  categories.value = catRes.data || []
  config.value = cfgRes.data || {}
  fetchList()
})
</script>
