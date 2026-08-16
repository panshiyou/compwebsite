<template>
  <footer class="bg-gray-900 text-gray-300 py-10 mt-16">
    <div class="container px-4 text-center">
      <p class="text-lg font-bold text-white mb-2">{{ config.company_name }}</p>
      <p class="text-sm">电话: {{ config.contact_phone }} | 邮箱: {{ config.contact_email }}</p>
      <p class="text-sm">地址: {{ config.contact_address }}</p>
      <p class="text-xs mt-4 text-gray-500">{{ config.copyright }}</p>
    </div>
  </footer>
</template>

<script setup>
defineProps({ config: { type: Object, default: () => ({}) } })
</script>
