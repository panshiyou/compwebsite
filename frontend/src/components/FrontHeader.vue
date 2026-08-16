<template>
  <header class="bg-white shadow fixed top-0 left-0 right-0 z-50">
    <div class="container flex items-center justify-between py-3 px-4">
      <router-link to="/" class="flex items-center gap-2 text-xl font-bold text-blue-600">
        <img src="/logo.png" alt="logo" class="h-8 w-8 object-contain" />
        建前博
      </router-link>

      <!-- Desktop nav -->
      <nav class="hidden md:flex gap-6">
        <router-link to="/" class="hover:text-blue-600">首页</router-link>
        <router-link to="/about" class="hover:text-blue-600">关于我们</router-link>
        <router-link to="/product" class="hover:text-blue-600">产品</router-link>
        <router-link to="/case" class="hover:text-blue-600">案例</router-link>
        <router-link to="/news" class="hover:text-blue-600">新闻</router-link>
        <router-link to="/team" class="hover:text-blue-600">团队</router-link>
        <router-link to="/contact" class="hover:text-blue-600">联系我们</router-link>
      </nav>

      <!-- Mobile hamburger -->
      <button class="md:hidden text-gray-600 p-2" @click="menuOpen = !menuOpen">
        <svg v-if="!menuOpen" xmlns="http://www.w3.org/2000/svg" class="h-6 w-6" fill="none" viewBox="0 0 24 24" stroke="currentColor">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 6h16M4 12h16M4 18h16" />
        </svg>
        <svg v-else xmlns="http://www.w3.org/2000/svg" class="h-6 w-6" fill="none" viewBox="0 0 24 24" stroke="currentColor">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12" />
        </svg>
      </button>
    </div>

    <!-- Mobile dropdown -->
    <nav v-if="menuOpen" class="md:hidden bg-white border-t px-4 py-4 flex flex-col gap-3" @click="menuOpen = false">
      <router-link to="/" class="hover:text-blue-600 py-1">首页</router-link>
      <router-link to="/about" class="hover:text-blue-600 py-1">关于我们</router-link>
      <router-link to="/product" class="hover:text-blue-600 py-1">产品</router-link>
      <router-link to="/case" class="hover:text-blue-600 py-1">案例</router-link>
      <router-link to="/news" class="hover:text-blue-600 py-1">新闻</router-link>
      <router-link to="/team" class="hover:text-blue-600 py-1">团队</router-link>
      <router-link to="/contact" class="hover:text-blue-600 py-1">联系我们</router-link>
    </nav>
  </header>
</template>

<script setup>
import { ref } from 'vue'
const menuOpen = ref(false)
</script>
