<template>
  <div>
    <h3 class="text-xl font-bold mb-6">{{ isEdit ? '编辑产品' : '新增产品' }}</h3>
    <el-form :model="form" label-width="80px" class="max-w-4xl">
      <el-form-item label="名称"><el-input v-model="form.name" /></el-form-item>
      <el-form-item label="封面">
        <div class="flex gap-2 items-start">
          <el-input v-model="form.cover" placeholder="封面图URL" class="flex-1" />
          <el-upload :show-file-list="false" :http-request="uploadCover" accept="image/*">
            <el-button type="primary" :loading="uploading">上传</el-button>
          </el-upload>
        </div>
        <img v-if="form.cover" :src="form.cover" class="mt-2 h-32 object-cover rounded border" />
      </el-form-item>
      <el-form-item label="排序"><el-input-number v-model="form.sort" :min="0" /></el-form-item>
      <el-form-item label="状态"><el-radio-group v-model="form.status"><el-radio :label="1">显示</el-radio><el-radio :label="0">隐藏</el-radio></el-radio-group></el-form-item>
      <el-form-item label="详情">
        <div class="border"><Toolbar :editor="editorRef" :defaultConfig="toolbarConfig" mode="default" /><Editor :defaultConfig="editorConfig" mode="default" v-model="form.content" @onCreated="handleCreated" style="height:400px;overflow-y:hidden" /></div>
      </el-form-item>
      <el-form-item><el-button type="primary" @click="save" :loading="saving">保存</el-button><el-button @click="$router.back()">取消</el-button></el-form-item>
    </el-form>
  </div>
</template>

<script setup>
import { ref, onMounted, reactive, shallowRef, computed, onBeforeUnmount } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import request from '../../utils/request'
import '@wangeditor/editor/dist/css/style.css'
import { Editor, Toolbar } from '@wangeditor/editor-for-vue'

const route = useRoute(); const router = useRouter()
const isEdit = computed(() => !!route.params.id)
const saving = ref(false)
const uploading = ref(false)
const form = reactive({ name: '', cover: '', content: '', sort: 0, status: 1 })
const editorRef = shallowRef()
const toolbarConfig = { excludeKeys: ['fullScreen'] }
const editorConfig = { placeholder: '请输入内容...', MENU_CONF: { uploadImage: { async customUpload(file, insertFn) { const fd = new FormData(); fd.append('file', file); const res = await request.post('/admin/file/upload', fd, {}); insertFn(res.data.fileUrl) } } } }

const uploadCover = async ({ file }) => {
  uploading.value = true
  try {
    const fd = new FormData(); fd.append('file', file)
    const res = await request.post('/admin/file/upload', fd, {})
    form.cover = res.data.fileUrl
    ElMessage.success('封面上传成功')
  } finally { uploading.value = false }
}

const handleCreated = (editor) => { editorRef.value = editor }

onMounted(async () => {
  if (isEdit.value) { const res = await request.get('/product/' + route.params.id); if (res.data) Object.assign(form, res.data) }
})

const save = async () => {
  if (!form.name) { ElMessage.warning('请输入名称'); return }
  saving.value = true
  try { const data = { ...form }; if (isEdit.value) data.id = Number(route.params.id); await request.post('/admin/product/save', data); ElMessage.success('保存成功'); router.push('/admin/product') } finally { saving.value = false }
}

onBeforeUnmount(() => { if (editorRef.value) editorRef.value.destroy() })
</script>
